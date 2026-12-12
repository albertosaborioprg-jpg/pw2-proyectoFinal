import { Toast } from 'https://cdn.jsdelivr.net/npm/bootstrap@6.0.0-alpha.2/dist/js/bootstrap.bundle.min.js';



document.addEventListener('click', function(e) {
    // Botón Sumar
    if (e.target.classList.contains('btn-sumar')) {
        const input = e.target.parentElement.querySelector('.input-contador');
        const valorActual = parseInt(input.value) || 0;
        const maximo = parseInt(input.getAttribute('max'));


        if (!isNaN(maximo) && valorActual >= maximo) {
            return;
        }
        input.value = valorActual + 1;
    }

    // Botón Restar
    if (e.target.classList.contains('btn-restar')) {
        const input = e.target.parentElement.querySelector('.input-contador');
        const valorActual = parseInt(input.value) || 0;
        const minimo = parseInt(input.getAttribute('min')) || 1;

        if (valorActual > minimo) {
            input.value = valorActual - 1;
        }
    }
});


document.addEventListener("DOMContentLoaded", () => {
    const toastEl = document.getElementById('cartToast');

    if (toastEl) {
        const toast = Toast.getOrCreateInstance(toastEl, {
            delay: 5000,
            autohide: true
        });
        console.log("Toast desplegado");
        toast.show();
    }
});