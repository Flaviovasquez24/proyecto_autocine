// Lógica de peliculas/detalle_pelicula.html: funciones por sede y día.
(() => {
    'use strict';

    const DATOS = window.DETALLE_PELICULA || {};
    const SEDES = DATOS.sedes || [];
    const FUNCIONES = DATOS.funciones || [];
    const URL_RESERVAR = DATOS.urlReservar || '/funciones/reservar';

    const hoy = new Date(); hoy.setHours(0, 0, 0, 0);
    const mas = n => new Date(hoy.getTime() + n * 864e5);
    // fechaHora puede llegar como texto ISO o como arreglo [año, mes, día, hora, min, seg]
    const aFecha = v => Array.isArray(v)
        ? new Date(v[0], v[1] - 1, v[2], v[3] || 0, v[4] || 0, v[5] || 0)
        : new Date(v);

    const $ = id => document.getElementById(id);
    const MES = ['Ene','Feb','Mar','Abr','May','Jun','Jul','Ago','Sep','Oct','Nov','Dic'];
    const DIA = ['DOM','LUN','MAR','MIÉ','JUE','VIE','SÁB'];
    const clave = d => `${d.getFullYear()}-${d.getMonth()}-${d.getDate()}`;
    const esc = s => String(s ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));

    let sedeId = SEDES[0]?.id;
    let diaSel = clave(mas(1));

    const delaSede = () => FUNCIONES.filter(f => f.estado !== false && f.sedeId === sedeId && aFecha(f.fechaHora) >= hoy);
    const deldia = k => delaSede().filter(f => clave(aFecha(f.fechaHora)) === k)
                                  .sort((a, b) => new Date(a.fechaHora) - new Date(b.fechaHora));

    function renderDias() {
        const dias = Array.from({ length: 7 }, (_, i) => mas(i));
        $('dias').innerHTML = dias.map((d, i) => {
            const k = clave(d), n = deldia(k).length, sel = k === diaSel;
            const etiqueta = i === 0 ? 'HOY' : i === 1 ? 'MAÑANA' : DIA[d.getDay()];
            return `<button type="button" role="tab" class="pd-dia" data-dia="${k}" aria-selected="${sel}">
                <span class="pd-dia-label">${etiqueta}</span>
                <span class="pd-dia-num">${d.getDate()} <span class="pd-dia-mes">${MES[d.getMonth()]}</span></span>
                <span class="pd-dia-count">${n === 0 ? 'sin funciones' : n === 1 ? '1 función' : n + ' funciones'}</span>
            </button>`;
        }).join('');
    }

    function renderFunciones() {
        const lista = deldia(diaSel);
        $('sinFunciones').hidden = lista.length > 0;
        $('funciones').innerHTML = lista.map(f => {
            const d = aFecha(f.fechaHora), p = n => String(n).padStart(2, '0');
            return `<article class="pd-func">
                <div class="pd-func-izq">
                    <div class="pd-hora">${p(d.getHours())}:${p(d.getMinutes())}<small>hs</small></div>
                    <div>
                        <h3 class="pd-func-titulo">${esc(f.sedeNombre)} — ${esc(f.salaNombre)}</h3>
                        <p class="pd-func-extra">
                            <span>Sintonía: FM 98.5</span><span>Láser 4K</span>
                        </p>
                        <p class="pd-bahias">
                            <svg class="pd-icon-sm" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="9"/><path d="M8 12l3 3 5-6"/></svg>
                            ${f.bahiasLibres ?? 56} bahías libres
                        </p>
                    </div>
                </div>
                <div class="pd-func-der">
                    <div class="pd-precio">
                        <div class="pd-precio-label">Precio por auto</div>
                        <div class="pd-precio-valor">S/ ${Number(f.precio).toFixed(2)}</div>
                    </div>
                    <a href="${URL_RESERVAR}?funcionId=${f.id}" class="pd-btn">
                        Seleccionar función
                        <svg class="pd-icon-sm" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M5 12h14M13 6l6 6-6 6"/></svg>
                    </a>
                </div>
            </article>`;
        }).join('');
    }

    $('sede').innerHTML = SEDES.map(s => `<option value="${s.id}">${esc(s.nombre)}</option>`).join('');
    $('sede').addEventListener('change', e => { sedeId = Number(e.target.value); renderDias(); renderFunciones(); });
    $('dias').addEventListener('click', e => {
        const b = e.target.closest('[data-dia]'); if (!b) return;
        diaSel = b.dataset.dia; renderDias(); renderFunciones();
    });

    renderDias();
    renderFunciones();
})();