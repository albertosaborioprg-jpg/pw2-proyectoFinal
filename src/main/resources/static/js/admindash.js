const form = document.getElementById("orderSearchForm");
const resultDiv = document.getElementById("orderResult");

form.addEventListener("submit", handleOrderSearch);

async function handleOrderSearch(event) {
    event.preventDefault();
    const orderId = document.getElementById("orderId").value;
    try {
        const order = await fetchOrder(orderId);
        displayOrder(order);
    } catch (error) {
        displayError(error.message);
    }
}

async function fetchOrder(orderId) {
    const response = await fetch(`/admin/api/orders/${orderId}`);
    if (!response.ok) {
        if (response.status === 404) {
            throw new Error("No se encontró el pedido.");
        }
        throw new Error("Ocurrió un error al consultar o el pedido no existe.");
    }
    return await response.json();
}

function displayOrder(order) {

    resultDiv.innerHTML = `
        <div class="card">
            <div class="card-body">

                <h5 class="card-title">
                    Pedido #${order.orderId}
                </h5>

                <p>
                    Estado actual:
                    <strong>${order.status}</strong>
                </p>

                <div class="mb-3">
                    <label for="newStatus" class="form-label">
                        Cambiar estado pedido
                    </label>

                    <select id="newStatus" class="form-select">
                        <option value="NUEVO">NUEVO</option>
                        <option value="PREPARACION">PREPARACION</option>
                        <option value="ENTREGADO">ENTREGADO</option>
                    </select>
                </div>

                <button
                    class="btn btn-success"
                    onclick="updateOrderStatus(${order.orderId})">
                    Actualizar estado
                </button>

                <div id="updateMessage" class="mt-3"></div>

            </div>
        </div>
    `;
}

function displayError(message) {

    resultDiv.innerHTML = `
        <div class="alert alert-danger">
            ${message}
        </div>
    `;
}


async function updateOrderStatus(orderId) {

    const status = document.getElementById("newStatus").value;

    try {

        const response = await fetch(
            `/admin/api/orders/${orderId}/status?status=${status}`,
            {
                method: "PATCH"
            }
        );

        if (!response.ok) {

            if (response.status === 404) {
                throw new Error("Pedido no encontrado.");
            }

            throw new Error("No fue posible actualizar el pedido.");
        }

        document.getElementById("updateMessage").innerHTML = `
            <div class="alert alert-success">
                Estado actualizado correctamente.
            </div>
        `;

        // Actualizar el estado mostrado en pantalla
        const statusText = resultDiv.querySelector("strong");

        if (statusText) {
            statusText.textContent = status;
        }

    } catch (error) {

        document.getElementById("updateMessage").innerHTML = `
            <div class="alert alert-danger">
                ${error.message}
            </div>
        `;
    }
}