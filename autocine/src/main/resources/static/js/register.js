// Lógica de auth/register.html: ver contraseñas y validaciones del formulario.
(() => {
    'use strict';

    const form = document.getElementById('form-registro');
    const mensaje = document.getElementById('mensaje-error');

    // Mostrar u ocultar contraseñas
    document.querySelectorAll('[data-toggle]').forEach(boton => {
        boton.addEventListener('click', () => {
            const input = document.getElementById(boton.dataset.toggle);
            input.type = input.type === 'password' ? 'text' : 'password';
        });
    });

    function mostrarError(texto) {
        mensaje.textContent = texto;
        mensaje.hidden = false;
    }

    // Validaciones básicas en el navegador (el servidor valida de nuevo)
    form.addEventListener('submit', evento => {
        mensaje.hidden = true;
        const nombre = form.nombre.value.trim();
        const email = form.email.value.trim();
        const clave = form.password.value;
        const clave2 = document.getElementById('password2').value;

        let error = null;
        if (!nombre) error = 'El nombre es obligatorio.';
        else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) error = 'El correo no tiene un formato válido.';
        else if (clave.length < 8 || !/[A-Za-z]/.test(clave) || !/\d/.test(clave))
            error = 'La contraseña debe tener mínimo 8 caracteres, con letras y números.';
        else if (clave !== clave2) error = 'Las contraseñas no coinciden.';
        else if (!document.getElementById('terminos').checked)
            error = 'Debes aceptar los términos y las políticas de privacidad.';

        if (error) {
            evento.preventDefault();
            mostrarError(error);
        }
    });
})();