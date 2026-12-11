// Lógica de sedes/lista_sedes.html: búsqueda, paginación y eliminación.
(() => {
    'use strict';

    /* ---------- Datos (los inyecta sedes/lista_sedes.html) ---------- */
    const SEDES      = window.SEDES || [];
    const URL_EDITAR = window.URL_EDITAR || '/sedes';        // → /sedes/{id}/editar
    const URL_API    = window.URL_API || '/api/sedes';       // DELETE /api/sedes/{id}

    /* ---------- Estado ---------- */
    const POR_PAGINA = 8;
    let pagina = 1;
    let texto = '';

    const $ = id => document.getElementById(id);
    const esc = s => String(s ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));

    const filtradas = () => {
        const q = texto.trim().toLowerCase();
        if (!q) return SEDES;
        return SEDES.filter(s => [s.nombre, s.ciudad, s.direccion, s.telefono]
            .some(v => String(v ?? '').toLowerCase().includes(q)));
    };

    /* ---------- Render ---------- */
    function fila(s) {
        const activo = s.estado !== false;
        const badge = activo
            ? '<span class="sd-badge sd-badge--activo">Activo</span>'
            : '<span class="sd-badge sd-badge--inactivo">Inactivo</span>';

        return `<tr>
            <td class="sd-cell-name">${esc(s.nombre)}</td>
            <td class="sd-cell">${esc(s.ciudad)}</td>
            <td class="sd-cell">${esc(s.direccion)}</td>
            <td class="sd-cell-phone">${esc(s.telefono) || '—'}</td>
            <td>${badge}</td>
            <td>
                <div class="sd-actions">
                    <a href="${URL_EDITAR}/${s.id}/editar" title="Editar" aria-label="Editar ${esc(s.nombre)}"
                       class="sd-action sd-action--edit">
                        <svg class="sd-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M12 20h9"/><path d="M16.5 3.5a2.1 2.1 0 0 1 3 3L7 19l-4 1 1-4 12.5-12.5z"/></svg>
                    </a>
                    <button type="button" data-del="${s.id}" title="Eliminar" aria-label="Eliminar ${esc(s.nombre)}"
                            class="sd-action sd-action--delete">
                        <svg class="sd-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M3 6h18M8 6V4h8v2M19 6l-1 14H6L5 6M10 11v6M14 11v6"/></svg>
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
        const sede = SEDES.find(s => String(s.id) === id);
        if (!confirm(`¿Eliminar la sede "${sede?.nombre ?? id}"?`)) return;

        try {
            const res = await fetch(`${URL_API}/${id}`, { method: 'DELETE' });
            if (!res.ok) throw new Error();
            SEDES.splice(SEDES.findIndex(s => String(s.id) === id), 1);
            render();
        } catch (_) {
            alert('No se pudo eliminar la sede.');
        }
    });

    render();
})();