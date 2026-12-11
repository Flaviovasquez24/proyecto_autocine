// Lógica de auth/login.html: mostrar/ocultar contraseña y usuarios de ejemplo.
(() => {
    'use strict';

    const inputCorreo = document.getElementById('username');
    const inputClave = document.getElementById('password');

    // Mostrar u ocultar la contraseña
    document.getElementById('toggle-password').addEventListener('click', () => {
        inputClave.type = inputClave.type === 'password' ? 'text' : 'password';
    });

    // Llenar el formulario con un usuario de ejemplo
    document.querySelectorAll('.demo-user').forEach(boton => {
        boton.addEventListener('click', () => {
            inputCorreo.value = boton.dataset.email;
            inputClave.value = boton.dataset.password;
            inputClave.focus();
        });
    });
})();