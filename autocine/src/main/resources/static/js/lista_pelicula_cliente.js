// Lógica de /peliculas (vista cliente): buscador, chips de categoría,
// selector de sede y póster roto. Plantilla: peliculas/lista_pelicula_cliente.html
(() => {
    'use strict';

    const buscador  = document.getElementById('buscador');
    const chips     = document.querySelectorAll('.chip');
    const tarjetas  = document.querySelectorAll('.pelicula');
    const vacio     = document.getElementById('sin-resultados');
    const cartelera = document.getElementById('cartelera');
    const selSede   = document.getElementById('select-sede');
    const formSede  = document.getElementById('form-sede');

    let categoria = 'todas';

    // ----- Filtros de cartelera (buscador + categoría) -----
    function aplicar() {
        const texto = buscador ? buscador.value.trim().toLowerCase() : '';
        let visibles = 0;

        tarjetas.forEach(t => {
            const titulo = t.dataset.titulo || '';
            const ok = titulo.includes(texto) &&
                       (categoria === 'todas' || t.dataset.categoria === categoria);
            t.hidden = !ok;
            if (ok) visibles++;
        });

        if (vacio) vacio.hidden = visibles !== 0 || tarjetas.length === 0;
    }

    if (buscador) buscador.addEventListener('input', aplicar);

    chips.forEach(chip => chip.addEventListener('click', () => {
        categoria = chip.dataset.categoria;
        chips.forEach(c => c.classList.toggle('chip--active', c === chip));
        aplicar();
    }));

    // ----- Sede: enviar el formulario al cambiar la selección -----
    if (selSede && formSede) {
        selSede.addEventListener('change', () => formSede.submit());
    }

    // ----- Póster: si la imagen no carga, se quita y queda el degradado -----
    if (cartelera) {
        // 'error' no burbujea: se escucha en fase de captura
        cartelera.addEventListener('error', e => {
            if (e.target instanceof HTMLImageElement) e.target.remove();
        }, true);

        // Imágenes que ya fallaron antes de que se registrara el listener
        cartelera.querySelectorAll('img').forEach(img => {
            if (img.complete && img.naturalWidth === 0) img.remove();
        });
    }

    aplicar();
})();