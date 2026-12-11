(() => {
    /* ---------- Datos y rutas (vienen del HTML) ---------- */
    const cfg = window.CONFITERIA_ADMIN || {};
    const PRODUCTOS = Array.isArray(cfg.productos) ? cfg.productos : [];
    const URL_EDITAR = cfg.urlEditar || '/confiteria';
    const URL_API = cfg.urlApi || '/api/confiteria';

    /* ---------- Estado ---------- */
    const POR_PAGINA = 8;
    let pagina = 1;
    let texto = '';

    const $ = id => document.getElementById(id);
    const esc = s => String(s ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));

    const precio = v => `S/ ${Number(v ?? 0).toFixed(2)}`;
    const agotado = p => !(p.stock > 0);

    const filtradas = () => {
        const q = texto.trim().toLowerCase();
        if (!q) return PRODUCTOS;
        return PRODUCTOS.filter(p => [p.nombre, p.tipo, p.sedeNombre]
            .some(v => String(v ?? '').toLowerCase().includes(q)));
    };

    /* ---------- Render ---------- */
    function miniatura(p) {
        // Si el producto tuviera imagenUrl se usa; si no, un cuadro con ícono.
        if (p.imagenUrl) {
            return `<img src="${esc(p.imagenUrl)}" alt="" loading="lazy"
                         class="conf-mini conf-mini--img" onerror="this.remove()">`;
        }
        return `<span class="conf-mini conf-mini--icono">
                    <svg class="conf-icono" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><path d="M3 6h18l-2 14H5L3 6zM8 6V4h8v2"/></svg>
                </span>`;
    }

    function fila(p) {
        const stock = agotado(p)
            ? '<span class="conf-badge conf-badge--agotado">Agotado</span>'
            : esc(p.stock);

        const badge = p.estado !== false
            ? '<span class="conf-badge conf-badge--ok">Disponible</span>'
            : '<span class="conf-badge conf-badge--off">No disponible</span>';

        return `<tr>
            <td>
                <div class="conf-celda-producto">
                    ${miniatura(p)}
                    <span class="conf-celda-nombre">${esc(p.nombre)}</span>
                </div>
            </td>
            <td class="conf-celda-tenue">${esc(p.tipo) || '—'}</td>
            <td class="conf-celda-suave">${precio(p.precio)}</td>
            <td class="conf-celda-suave">${stock}</td>
            <td class="conf-celda-tenue">${esc(p.sedeNombre) || '—'}</td>
            <td>${badge}</td>
            <td>
                <div class="conf-acciones">
                    <a href="${URL_EDITAR}/${p.id}/editar" title="Editar" aria-label="Editar ${esc(p.nombre)}"
                       class="conf-accion">
                        <svg class="conf-icono" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M12 20h9"/><path d="M16.5 3.5a2.1 2.1 0 0 1 3 3L7 19l-4 1 1-4 12.5-12.5z"/></svg>
                    </a>
                    <button type="button" data-del="${p.id}" title="Eliminar" aria-label="Eliminar ${esc(p.nombre)}"
                            class="conf-accion conf-accion--eliminar">
                        <svg class="conf-icono" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M3 6h18M8 6V4h8v2M19 6l-1 14H6L5 6M10 11v6M14 11v6"/></svg>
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
        const prod = PRODUCTOS.find(p => String(p.id) === id);
        if (!confirm(`¿Eliminar el producto "${prod?.nombre ?? id}"?`)) return;

        try {
            const res = await fetch(`${URL_API}/${id}`, { method: 'DELETE' });
            if (!res.ok) {
                const err = await res.json().catch(() => ({}));
                throw new Error(err.message || err.mensaje || 'No se pudo eliminar el producto.');
            }
            PRODUCTOS.splice(PRODUCTOS.findIndex(p => String(p.id) === id), 1);
            render();
        } catch (ex) {
            alert(ex.message || 'No se pudo eliminar el producto.');
        }
    });

    /* ---------- Modal crear/editar: Esc para cerrar ---------- */
    if ($('modal-confiteria')) {
        document.addEventListener('keydown', e => {
            if (e.key === 'Escape') window.location.href = URL_EDITAR;
        });
    }

    render();
})();
