// Lógica de confiteria/lista_confiteria_cliente.html: catálogo por sede y carrito.
(() => {
    'use strict';

    /* ---------- Datos (los inyecta confiteria/lista_confiteria_cliente.html) ---------- */
    const DATOS = window.CONFITERIA_CLIENTE || {};
    const PRODUCTOS = DATOS.productos || [];
    const SEDES = DATOS.sedes || [];

    /* ---------- Estado ---------- */
    const KEY = 'autocine.carrito';
    const $ = id => document.getElementById(id);
    const money = n => 'S/ ' + Number(n).toFixed(2);
    const ICONOS = {
        'Bebidas':'M8 2h8l-1 6a3 3 0 0 1-6 0L8 2zM12 11v9M8 21h8',
        'Combos':'M4 7h16v4H4zM6 11v9h12v-9M12 7v13',
        'Dulces':'M12 12m-4 0a4 4 0 1 0 8 0a4 4 0 1 0-8 0M3 8l4 2M21 16l-4-2M3 16l4-2M21 8l-4 2',
        'Popcorn / Canchita':'M6 8h12l-1.5 13h-9L6 8zM7 8a3 3 0 0 1 5-2 3 3 0 0 1 5 2',
        'Snacks':'M3 18l9-14 9 14H3z'
    };
    let sedeId = SEDES[0]?.id;
    let categoria = 'Todos';
    let carrito = {};
    try { carrito = JSON.parse(sessionStorage.getItem(KEY)) || {}; } catch (e) {}

    const guardar = () => { try { sessionStorage.setItem(KEY, JSON.stringify(carrito)); } catch (e) {} };
    const porSede = () => PRODUCTOS.filter(p => p.estado !== false && p.sedeId === sedeId);
    const agotado = p => !(p.stock > 0);
    const cant = id => carrito[id]?.cant || 0;

    function esc(s) { return String(s ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c])); }

    /* ---------- Render ---------- */
    function renderSedes() {
        $('sede').innerHTML = SEDES.map(s => `<option value="${s.id}">${esc(s.nombre)}</option>`).join('');
        $('sede').value = sedeId;
    }

    function renderCategorias() {
        const tipos = ['Todos', ...new Set(porSede().map(p => p.tipo).filter(Boolean))];
        if (!tipos.includes(categoria)) categoria = 'Todos';
        $('categorias').innerHTML = tipos.map(t => {
            const activo = t === categoria;
            const icono = ICONOS[t] ? `<svg class="cli-icono cli-icono--sm" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="${ICONOS[t]}"/></svg>` : '';
            return `<button type="button" data-cat="${esc(t)}"
                class="cli-chip${activo ? ' cli-chip--activo' : ''}">${icono}${esc(t)}</button>`;
        }).join('');
    }

    function tarjeta(p) {
        const sin = agotado(p), n = cant(p.id);
        const img = p.imagenUrl
            ? `<img src="${esc(p.imagenUrl)}" alt="${esc(p.nombre)}" loading="lazy" class="cli-tarjeta__img">`
            : `<div class="cli-tarjeta__img cli-tarjeta__img--vacia">
                   <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round"><path d="${ICONOS[p.tipo] || ICONOS['Snacks']}"/></svg>
               </div>`;
        const badge = sin
            ? '<span class="cli-tarjeta__estado cli-tarjeta__estado--agotado">Agotado por hoy</span>'
            : '<span class="cli-tarjeta__estado cli-tarjeta__estado--ok">Disponible</span>';
        const boton = sin
            ? '<button type="button" disabled class="cli-no-disponible">No disponible</button>'
            : `<button type="button" data-add="${p.id}" class="cli-agregar">
                   <span class="cli-agregar__mas">+</span> Agregar${n ? ` (${n})` : ''}</button>`;
        return `<article class="cli-tarjeta${sin ? ' cli-tarjeta--agotado' : ''}">
            <div class="cli-tarjeta__media">${img}${badge}</div>
            <div class="cli-tarjeta__cuerpo">
                <h3 class="cli-tarjeta__nombre">${esc(p.nombre)}</h3>
                <p class="cli-tarjeta__desc">${esc(p.descripcion)}</p>
                <div class="cli-tarjeta__pie">
                    <div>
                        <div class="cli-tarjeta__precio-etiqueta">Precio</div>
                        <div class="cli-tarjeta__precio">${money(p.precio)}</div>
                    </div>
                    ${boton}
                </div>
            </div>
        </article>`;
    }

    function renderGrid() {
        const lista = porSede().filter(p => categoria === 'Todos' || p.tipo === categoria);
        $('grid').innerHTML = lista.map(tarjeta).join('');
        $('vacio').hidden = lista.length > 0;
    }

    function renderCarrito() {
        const ids = Object.keys(carrito).filter(id => carrito[id].cant > 0);
        const items = ids.reduce((s, id) => s + carrito[id].cant, 0);
        const subtotal = ids.reduce((s, id) => s + carrito[id].cant * carrito[id].precio, 0);

        $('items').textContent = `${items} ${items === 1 ? 'ítem' : 'ítems'}`;
        $('carritoVacio').hidden = ids.length > 0;
        $('lineas').innerHTML = ids.map(id => {
            const l = carrito[id];
            return `<li class="cli-linea">
                <div class="cli-linea__info">
                    <p class="cli-linea__nombre">${esc(l.nombre)}</p>
                    <p class="cli-linea__precio">${money(l.precio)} c/u</p>
                </div>
                <div class="cli-cantidad">
                    <button type="button" data-del="${id}" aria-label="Quitar" class="cli-cantidad__boton cli-cantidad__boton--quitar">
                        <svg class="cli-icono cli-icono--sm" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M4 7h16M10 11v6M14 11v6M6 7l1 13h10l1-13M9 7V4h6v3"/></svg>
                    </button>
                    <button type="button" data-menos="${id}" aria-label="Menos" class="cli-cantidad__boton">−</button>
                    <span class="cli-cantidad__valor">${l.cant}</span>
                    <button type="button" data-mas="${id}" aria-label="Más" class="cli-cantidad__boton">+</button>
                </div>
            </li>`;
        }).join('');
        $('subtotal').textContent = money(subtotal);
        $('total').textContent = money(subtotal);
        $('continuar').setAttribute('aria-disabled', items === 0 ? 'true' : 'false');
        $('vaciar').classList.toggle('cli-invisible', items === 0);
    }

    const renderTodo = () => { renderCategorias(); renderGrid(); renderCarrito(); };

    /* ---------- Acciones ---------- */
    function cambiar(id, delta) {
        const p = PRODUCTOS.find(x => String(x.id) === String(id));
        if (!p) return;
        const actual = carrito[id]?.cant || 0;
        const nueva = Math.max(0, Math.min(actual + delta, p.stock ?? 99));  // no superar stock
        if (nueva === 0) delete carrito[id];
        else carrito[id] = { nombre: p.nombre, precio: Number(p.precio), cant: nueva, sedeId: p.sedeId };
        guardar(); renderGrid(); renderCarrito();
    }

    document.addEventListener('click', e => {
        const t = e.target.closest('[data-add],[data-mas],[data-menos],[data-del],[data-cat]');
        if (!t) return;
        if (t.dataset.add)   cambiar(t.dataset.add, 1);
        if (t.dataset.mas)   cambiar(t.dataset.mas, 1);
        if (t.dataset.menos) cambiar(t.dataset.menos, -1);
        if (t.dataset.del)   cambiar(t.dataset.del, -Infinity);
        if (t.dataset.cat)   { categoria = t.dataset.cat; renderCategorias(); renderGrid(); }
    });

    $('vaciar').addEventListener('click', () => { carrito = {}; guardar(); renderGrid(); renderCarrito(); });
    $('continuar').addEventListener('click', e => { if ($('continuar').getAttribute('aria-disabled') === 'true') e.preventDefault(); });
    $('sede').addEventListener('change', e => {
        sedeId = Number(e.target.value);
        carrito = {};                      // el pedido es por sede
        guardar(); categoria = 'Todos'; renderTodo();
    });

    renderSedes();
    renderTodo();
})();