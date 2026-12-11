(function () {
    'use strict';

    const $ = id => document.getElementById(id);

    /* ---- Mensajes de error por campo ---- */
    function error(campo, msg) {
        const p = document.querySelector(`[data-error="${campo}"]`);
        const input = $(campo);
        if (!p) return;
        p.textContent = msg || '';
        p.hidden = !msg;
        if (input) input.classList.toggle('perf-input--error', !!msg);
    }

    /* ---- Iniciales del avatar ---- */
    function actualizarIniciales() {
        const partes = ($('nombre').value || '').trim().split(/\s+/).filter(Boolean);
        const txt = partes.length > 1
            ? partes[0][0] + partes[partes.length - 1][0]
            : (partes[0] || '?').slice(0, 2);
        $('iniciales').textContent = txt.toUpperCase();
    }
    $('nombre').addEventListener('input', actualizarIniciales);
    actualizarIniciales();

    /* ---- Mostrar / ocultar contraseña ---- */
    document.querySelectorAll('[data-toggle-pass]').forEach(btn => {
        btn.addEventListener('click', () => {
            const input = $(btn.dataset.target);
            input.type = input.type === 'password' ? 'text' : 'password';
        });
    });

    /* ---- Validación: datos personales ---- */
    $('formDatos').addEventListener('submit', e => {
        let ok = true;
        const nombre = $('nombre').value.trim();
        const email = $('email').value.trim();

        error('nombre', ''); error('email', '');
        if (!nombre) { error('nombre', 'El nombre es obligatorio.'); ok = false; }
        else if (nombre.length > 100) { error('nombre', 'Máximo 100 caracteres.'); ok = false; }

        if (!email) { error('email', 'El correo es obligatorio.'); ok = false; }
        else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) { error('email', 'El correo no tiene un formato válido.'); ok = false; }

        if (!ok) e.preventDefault();
    });

    /* ---- Validación: contraseña ---- */
    $('formPassword').addEventListener('submit', e => {
        let ok = true;
        const actual = $('passwordActual').value;
        const nueva = $('passwordNueva').value;
        const confirma = $('passwordConfirma').value;

        ['passwordActual', 'passwordNueva', 'passwordConfirma'].forEach(c => error(c, ''));

        if (!actual) { error('passwordActual', 'Ingresa tu contraseña actual.'); ok = false; }

        if (nueva.length < 8 || nueva.length > 60) {
            error('passwordNueva', 'Debe tener entre 8 y 60 caracteres.'); ok = false;
        } else if (!/[A-Za-z]/.test(nueva) || !/\d/.test(nueva)) {
            error('passwordNueva', 'Debe incluir letras y números.'); ok = false;
        } else if (nueva === actual) {
            error('passwordNueva', 'La nueva contraseña debe ser distinta a la actual.'); ok = false;
        }

        if (confirma !== nueva) { error('passwordConfirma', 'Las contraseñas no coinciden.'); ok = false; }

        if (!ok) e.preventDefault();
    });
})();