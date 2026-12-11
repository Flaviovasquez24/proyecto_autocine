(function () {
    'use strict';

    const modal = document.getElementById('modalPase');
    const $ = id => document.getElementById(id);

    /* ---- Confirmación al cancelar ---- */
    document.querySelectorAll('form[data-confirm]').forEach(form => {
        form.addEventListener('submit', e => {
            if (!window.confirm(form.dataset.confirm)) e.preventDefault();
        });
    });

    /* ---- Pase de ingreso ---- */
    function abrirPase(btn) {
        const { codigo, pelicula, placa, bahia } = btn.dataset;
        $('paseTitulo').textContent = pelicula;
        $('paseCodigo').textContent = '#' + codigo;
        $('paseDetalle').textContent = `${placa} · Bahía ${bahia}`;
        $('paseQr').innerHTML = qrPlaceholder(codigo);
        modal.hidden = false;
        modal.querySelector('[data-cerrar-pase]').focus();
    }

    function cerrarPase() {
        modal.hidden = true;
    }

    /* Marcador visual (NO es un QR válido). Reemplázalo por una librería QR
       o por una imagen generada en el servidor, p. ej. /reservas/{codigo}/qr.png */
    function qrPlaceholder(texto) {
        let h = 0;
        for (const c of texto) h = (h * 31 + c.charCodeAt(0)) >>> 0;
        let celdas = '';
        for (let y = 0; y < 21; y++) {
            for (let x = 0; x < 21; x++) {
                h = (h * 1664525 + 1013904223) >>> 0;
                if (h & 0x8000) celdas += `<rect x="${x}" y="${y}" width="1" height="1"/>`;
            }
        }
        return `<svg viewBox="0 0 21 21" fill="#0e0f13" shape-rendering="crispEdges" aria-label="Código del pase">${celdas}</svg>`;
    }

    document.addEventListener('click', e => {
        const pase = e.target.closest('[data-pase]');
        if (pase) return abrirPase(pase);
        if (e.target.closest('[data-cerrar-pase]') || e.target === modal) cerrarPase();
    });

    document.addEventListener('keydown', e => {
        if (e.key === 'Escape') cerrarPase();
    });
})();