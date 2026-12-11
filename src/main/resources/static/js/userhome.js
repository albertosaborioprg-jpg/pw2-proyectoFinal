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


document.addEventListener("DOMContentLoaded", function() {
    var toastEl = document.getElementById('cartToast');

    if (toastEl) {
        var toast = new bootstrap.Toast(toastEl, {
            delay: 5000 // It will hide automatically after 4 seconds
        });
        console.log("Toast desplegado");
        toast.show();
    }
});