// Lógica de funciones/reservar_funcion.html: día, horario, ocupantes, vehículo y total.
(() => {
    'use strict';

    // ---------- Configuración de tarifas ----------
    const MAX_OCUPANTES = 5;
    const MIN_OCUPANTES = 1;
    const PERSONAS_INCLUIDAS = 2;
    const TARIFA_EXTRA = 15;

    // ---------- Estado ----------
    const estado = { funcion: null, fecha: null, ocupantes: 2, tipo: 'SEDAN', tipoNombre: 'Sedán' };

    const $ = id => document.getElementById(id);
    const soles = n => 'S/ ' + Number(n).toFixed(2);
    const MESES = ['Ene', 'Feb', 'Mar', 'Abr', 'May', 'Jun', 'Jul', 'Ago', 'Sep', 'Oct', 'Nov', 'Dic'];
    const DIAS = ['Dom', 'Lun', 'Mar', 'Mié', 'Jue', 'Vie', 'Sáb'];

    const funciones = [...document.querySelectorAll('#datos-funciones span')].map(s => ({
        id: s.dataset.id, fecha: s.dataset.fecha, hora: s.dataset.hora,
        sala: s.dataset.sala, sede: s.dataset.sede, precio: parseFloat(s.dataset.precio)
    })).sort((a, b) => (a.fecha + a.hora).localeCompare(b.fecha + b.hora));

    const fechaLocal = iso => { const [y, m, d] = iso.split('-').map(Number); return new Date(y, m - 1, d); };

    function etiquetaDia(iso) {
        const f = fechaLocal(iso);
        const hoy = new Date(); hoy.setHours(0, 0, 0, 0);
        const dif = Math.round((f - hoy) / 86400000);
        return dif === 0 ? 'Hoy' : dif === 1 ? 'Mañana' : DIAS[f.getDay()];
    }

    // ---------- Días y horarios ----------
    function pintarDias() {
        const cont = $('dias');
        cont.innerHTML = '';
        const fechas = [...new Set(funciones.map(f => f.fecha))];
        fechas.forEach(iso => {
            const f = fechaLocal(iso);
            const activo = iso === estado.fecha;
            const b = document.createElement('button');
            b.type = 'button';
            b.className = 'res-dia' + (activo ? ' res-dia--activo' : '');
            b.innerHTML = '<span class="res-dia__etiqueta">' + etiquetaDia(iso) + '</span>' +
                '<span class="res-dia__num">' + f.getDate() + '</span>' +
                '<span class="res-dia__mes">' + MESES[f.getMonth()] + '</span>';
            b.addEventListener('click', () => {
                estado.fecha = iso;
                estado.funcion = funciones.find(x => x.fecha === iso);
                pintarDias(); pintarHorarios(); actualizar();
            });
            cont.appendChild(b);
        });
    }

    function pintarHorarios() {
        const cont = $('horarios');
        cont.innerHTML = '';
        funciones.filter(f => f.fecha === estado.fecha).forEach(f => {
            const activo = estado.funcion && estado.funcion.id === f.id;
            const b = document.createElement('button');
            b.type = 'button';
            b.className = 'res-horario' + (activo ? ' res-horario--activo' : '');
            b.innerHTML = '<svg xmlns="http://www.w3.org/2000/svg" class="res-icono res-icono--sm" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="9"/><path d="M12 7v5l3 2"/></svg>' +
                '<strong>' + f.hora + '</strong><span class="res-horario__sala">' + f.sala + '</span>';
            b.addEventListener('click', () => { estado.funcion = f; pintarHorarios(); actualizar(); });
            cont.appendChild(b);
        });
    }

    // ---------- Cálculo ----------
    function totalConfiteria() {
        let total = 0;
        document.querySelectorAll('.producto').forEach(p => {
            const cant = parseInt(p.querySelector('.cantidad-producto').value, 10) || 0;
            total += cant * parseFloat(p.dataset.precio);
        });
        return total;
    }

    function actualizar() {
        const f = estado.funcion;
        const base = f ? f.precio : 0;
        const extras = Math.max(0, estado.ocupantes - PERSONAS_INCLUIDAS);
        const costoExtra = extras * TARIFA_EXTRA;
        const confiteria = totalConfiteria();

        $('ocupantes').value = estado.ocupantes;
        $('menos').disabled = estado.ocupantes <= MIN_OCUPANTES;
        $('mas').disabled = estado.ocupantes >= MAX_OCUPANTES;
        $('txt-base').textContent = base.toFixed(2);
        $('txt-extra').textContent = TARIFA_EXTRA.toFixed(2);

        $('funcionId').value = f ? f.id : '';
        $('res-sede').textContent = f ? f.sede : 'Sede';
        $('res-sala').textContent = f ? f.sala : 'Sala';
        $('res-funcion').textContent = f
            ? DIAS[fechaLocal(f.fecha).getDay()] + ', ' + String(fechaLocal(f.fecha).getDate()).padStart(2, '0') + ' ' + MESES[fechaLocal(f.fecha).getMonth()] + '. · ' + f.hora
            : '—';
        $('res-vehiculo').textContent = ($('placa').value.trim().toUpperCase() || '—') + ' · ' + estado.tipoNombre;
        $('res-ocupantes').textContent = estado.ocupantes + (estado.ocupantes === 1 ? ' persona' : ' personas');
        $('res-etiqueta-base').textContent = 'Pase de auto (base ' + PERSONAS_INCLUIDAS + ' pers.)';
        $('res-base').textContent = soles(base);

        $('fila-extra').hidden = extras === 0;
        $('res-etiqueta-extra').textContent = extras + (extras === 1 ? ' persona adicional' : ' personas adicionales');
        $('res-extra').textContent = soles(costoExtra);

        $('fila-confiteria').hidden = confiteria === 0;
        $('res-confiteria').textContent = soles(confiteria);

        $('res-total').textContent = soles(base + costoExtra + confiteria);
    }

    // ---------- Ocupantes ----------
    $('max-ocupantes').textContent = MAX_OCUPANTES;
    $('menos').addEventListener('click', () => { if (estado.ocupantes > MIN_OCUPANTES) { estado.ocupantes--; actualizar(); } });
    $('mas').addEventListener('click', () => { if (estado.ocupantes < MAX_OCUPANTES) { estado.ocupantes++; actualizar(); } });

    // ---------- Placa (formato ABC-123) ----------
    const placa = $('placa');
    placa.addEventListener('input', () => {
        let v = placa.value.toUpperCase().replace(/[^A-Z0-9]/g, '').slice(0, 6);
        placa.value = v.length > 3 ? v.slice(0, 3) + '-' + v.slice(3) : v;
        actualizar();
    });

    // ---------- Tipo de vehículo ----------
    document.querySelectorAll('.tipo').forEach(btn => btn.addEventListener('click', () => {
        estado.tipo = btn.dataset.tipo;
        estado.tipoNombre = btn.dataset.nombre;
        $('tipoVehiculo').value = estado.tipo;
        document.querySelectorAll('.tipo').forEach(b => {
            b.classList.toggle('res-tipo--activo', b === btn);
        });
        actualizar();
    }));

    // ---------- Confitería ----------
    $('toggle-productos').addEventListener('click', e => {
        const panel = $('panel-productos');
        panel.hidden = !panel.hidden;
        e.currentTarget.setAttribute('aria-expanded', String(!panel.hidden));
        e.currentTarget.textContent = panel.hidden ? 'Agregar productos' : 'Ocultar productos';
    });
    document.querySelectorAll('.cantidad-producto').forEach(i => i.addEventListener('input', actualizar));

    // ---------- Validación y envío ----------
    $('form-reserva').addEventListener('submit', e => {
        const error = $('error-form');
        error.hidden = true;
        let msg = null;
        if (!estado.funcion) msg = 'Selecciona un día y un horario de proyección.';
        else if (!/^[A-Z0-9]{3}-[0-9]{3}$/.test(placa.value)) {
            msg = 'La placa debe tener el formato ABC-123.';
            placa.focus();
        }
        if (msg) { e.preventDefault(); error.textContent = msg; error.hidden = false; }
    });

    // ---------- Inicio ----------
    (function iniciar() {
        if (funciones.length === 0) {
            $('sin-funciones').hidden = false;
            actualizar();
            return;
        }
        const preseleccion = String((window.RESERVA && window.RESERVA.funcionId) ?? '');
        estado.funcion = funciones.find(f => f.id === preseleccion) || funciones[0];
        estado.fecha = estado.funcion.fecha;
        pintarDias(); pintarHorarios(); actualizar();
    })();
})();