/* lista_categoria.js
   Ubicación: src/main/resources/static/js/lista_categoria.js
   Espera (definidos en lista_categoria.html):
     window.CATEGORIAS  → lista de { id, nombre, descripcion }
     window.URL_EDITAR  → base de la ruta de edición (/categorias)
     window.URL_API     → base de la API (/api/categorias)
*/
(function () {
    'use strict';

    /* ---------- Datos ---------- */
    const CATEGORIAS = Array.isArray(window.CATEGORIAS) ? window.CATEGORIAS : [
        { id: 1, nombre: 'Acción', descripcion: 'Persecuciones, peleas y mucha adrenalina.' },
        { id: 2, nombre: 'Animación', descripcion: 'Películas animadas para toda la familia.' },
        { id: 3, nombre: 'Ciencia ficción', descripcion: 'Viajes espaciales, futuros posibles y tecnología.' },
        { id: 4, nombre: 'Terror', descripcion: 'Suspenso y miedo para quienes se animan.' }
    ];
    const URL_EDITAR = window.URL_EDITAR || '/categorias';
    const URL_API = window.URL_API || '/api/categorias';

    /* ---------- Estado ---------- */
    const POR_PAGINA = 8;
    let pagina = 1;
    let texto = '';

    const $ = id => document.getElementById(id);
    const esc = s => String(s ?? '').replace(/[&<>"']/g, c => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c]));

    const filtradas = () => {
        const q = texto.trim().toLowerCase();
        if (!q) return CATEGORIAS;
        return CATEGORIAS.filter(c => [c.nombre, c.descripcion]
            .some(v => String(v ?? '').toLowerCase().includes(q)));
    };

    /* ---------- Render ---------- */
    function fila(c) {
        return `<tr>
            <td class="cat-celda-nombre">${esc(c.nombre)}</td>
            <td class="cat-celda-descripcion">${esc(c.descripcion) || '—'}</td>
            <td>
                <div class="cat-acciones">
                    <a href="${URL_EDITAR}/${c.id}/editar" title="Editar" aria-label="Editar ${esc(c.nombre)}"
                       class="cat-accion">
                        <svg class="cat-icono" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M12 20h9"/><path d="M16.5 3.5a2.1 2.1 0 0 1 3 3L7 19l-4 1 1-4 12.5-12.5z"/></svg>
                    </a>
                    <button type="button" data-del="${c.id}" title="Eliminar" aria-label="Eliminar ${esc(c.nombre)}"
                            class="cat-accion cat-accion--eliminar">
                        <svg class="cat-icono" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M3 6h18M8 6V4h8v2M19 6l-1 14H6L5 6M10 11v6M14 11v6"/></svg>
                    </button>
                </div>
            </td>
        </tr>`;
    }

    function render() {
        const lista = filtradas();
        const total = lista.length;
        const paginas = Math.max(1, Math.ceil(total / POR_PAGINA));
        pagina = Math.min(pagina, paginas);

        const ini = (pagina - 1) * POR_PAGINA;
        const vista = lista.slice(ini, ini + POR_PAGINA);

        $('filas').innerHTML = vista.map(fila).join('');
        $('vacio').hidden = total > 0;
        $('resumen').textContent = total
            ? `Mostrando ${ini + 1}–${ini + vista.length} de ${total}`
            : 'Mostrando 0–0 de 0';
        $('pagina').textContent = `${pagina} / ${paginas}`;
        $('prev').disabled = pagina <= 1;
        $('next').disabled = pagina >= paginas;
    }

    /* ---------- Eventos ---------- */
    $('buscar').addEventListener('input', e => { texto = e.target.value; pagina = 1; render(); });
    $('prev').addEventListener('click', () => { pagina--; render(); });
    $('next').addEventListener('click', () => { pagina++; render(); });

    $('filas').addEventListener('click', async e => {
        const btn = e.target.closest('[data-del]');
        if (!btn) return;
        const id = btn.dataset.del;
        const cat = CATEGORIAS.find(c => String(c.id) === id);
        if (!confirm(`¿Eliminar la categoría "${cat?.nombre ?? id}"?`)) return;

        try {
            const res = await fetch(`${URL_API}/${id}`, { method: 'DELETE' });
            if (!res.ok) throw new Error();
            CATEGORIAS.splice(CATEGORIAS.findIndex(c => String(c.id) === id), 1);
            render();
        } catch (_) {
            alert('No se pudo eliminar la categoría.');
        }
    });

    /* ---------- Modal crear/editar: Esc para cerrar ---------- */
    if ($('modal-categoria')) {
        document.addEventListener('keydown', e => {
            if (e.key === 'Escape') window.location.href = URL_EDITAR;
        });
    }

    render();
})();
