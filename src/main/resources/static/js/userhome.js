import { Toast } from 'https://cdn.jsdelivr.net/npm/bootstrap@6.0.0-alpha.2/dist/js/bootstrap.bundle.min.js';

document.addEventListener('click', e => {

    const sumar = e.target.classList.contains('btn-sumar');
    const restar = e.target.classList.contains('btn-restar');

    if (!sumar && !restar) return;

    const input = e.target.parentElement.querySelector('.input-contador');
    const valor = parseInt(input.value) || 0;

    if (sumar) {
        const max = parseInt(input.max);

        if (!isNaN(max) && valor >= max) return;

        input.value = valor + 1;
    }

    if (restar) {
        const min = parseInt(input.min) || 1;

        if (valor > min) {
            input.value = valor - 1;
        }
    }
});

document.addEventListener('DOMContentLoaded', () => {
    const toastEl = document.getElementById('cartToast');

    if (toastEl) {
        Toast.getOrCreateInstance(toastEl, {
            delay: 5000,
            autohide: true
        }).show();
    }
});