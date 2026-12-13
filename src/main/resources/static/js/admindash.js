const form     = document.getElementById("orderSearchForm");
const resultDiv = document.getElementById("orderResult");

form.addEventListener("submit", handleOrderSearch);

async function handleOrderSearch(event) {
    event.preventDefault();

    const orderId = document.getElementById("orderId").value.trim();
    if (!orderId) return;

    resultDiv.innerHTML = `
        <div class="text-center py-4">
            <div class="spinner-border text-primary" role="status" aria-hidden="true"></div>
            <div class="mt-2 text-muted small">Buscando pedido…</div>
        </div>`;

    try {
        const order = await fetchOrder(orderId);
        displayOrder(order);
    } catch (error) {
        displayError(error.message);
    }
}

async function fetchOrder(orderId) {
    const response = await fetch(`/api/v1/orders/${orderId}`, {
        method: "GET",
        headers: { "Accept": "application/json" }
    });

    if (!response.ok) {
        if (response.status === 404) throw new Error("No se encontró el pedido.");
        throw new Error("Ocurrió un error al consultar el pedido.");
    }
    return await response.json();
}

function displayOrder(order) {
    // El DTO tiene `orderId`; dejamos fallback por compatibilidad
    const id = order.orderId ?? order.id;
    const status = (order.status || "NUEVO").toUpperCase();
    const statusLower = status.toLowerCase();

    resultDiv.innerHTML = `
        <div class="order-card">

            <div class="order-card-header">
                <div class="order-card-meta">
                    <span class="order-card-id">Pedido</span>
                    <span class="order-card-date">#${id}</span>
                </div>
                <span class="order-status order-status-${statusLower}">${escapeHtml(status)}</span>
            </div>

            <div class="order-card-body-form">

                <div>
                    <label for="shippingAddress" class="form-label admin-form-label">
                        Dirección de envío
                    </label>
                    <input type="text"
                           id="shippingAddress"
                           class="form-control admin-input"
                           value="${escapeHtml(order.shippingAddress ?? "")}">
                </div>

                <div>
                    <label for="newStatus" class="form-label admin-form-label">
                        Estado del pedido
                    </label>
                    <select id="newStatus" class="form-select admin-input">
                        ${["NUEVO", "PREPARACION", "ENTREGADO"].map(s =>
        `<option value="${s}" ${order.status === s ? "selected" : ""}>${s}</option>`
    ).join("")}
                    </select>
                </div>

                <div id="updateMessage"></div>

            </div>

            <div class="order-card-footer">
                <span class="order-card-address">
                    <span class="order-address-label">Nota:</span>
                    <span class="order-address-value">
                        Los cambios se aplican al pulsar el botón.
                    </span>
                </span>
                <button type="button"
                        class="btn-admin-primary"
                        onclick="updateOrder(${id})">
                    💾 Guardar cambios
                </button>
            </div>

        </div>`;
}

function displayError(message) {
    resultDiv.innerHTML = `
        <div class="cart-alert cart-alert-danger">
            <div class="cart-alert-icon">⚠️</div>
            <div class="cart-alert-content">
                <strong class="cart-alert-title">No se pudo completar la búsqueda</strong>
                <p class="cart-alert-message">${escapeHtml(message)}</p>
            </div>
        </div>`;
}

async function updateOrder(orderId) {
    const status          = document.getElementById("newStatus").value;
    const shippingAddress = document.getElementById("shippingAddress").value;
    const msg             = document.getElementById("updateMessage");

    msg.innerHTML = `<div class="text-muted small py-2">Guardando cambios…</div>`;

    try {
        const response = await fetch(`/api/v1/orders/${orderId}`, {
            method: "PATCH",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ status, shippingAddress })
        });

        if (!response.ok) {
            if (response.status === 404) throw new Error("Pedido no encontrado.");
            throw new Error("No fue posible actualizar el pedido.");
        }

        const updatedOrder = await response.json();

        msg.innerHTML = `
            <div class="cart-alert cart-alert-success mt-0">
                <div class="cart-alert-icon">✅</div>
                <div class="cart-alert-content">
                    <strong class="cart-alert-title">Pedido actualizado</strong>
                    <p class="cart-alert-message">Los cambios se guardaron correctamente.</p>
                </div>
            </div>`;

        // Refrescar el badge del header
        const badge = document.querySelector(".order-status");
        if (badge) {
            badge.textContent = updatedOrder.status;
            badge.className = `order-status order-status-${updatedOrder.status.toLowerCase()}`;
        }

        document.getElementById("newStatus").value = updatedOrder.status;

    } catch (error) {
        msg.innerHTML = `
            <div class="cart-alert cart-alert-danger mt-0">
                <div class="cart-alert-icon">⚠️</div>
                <div class="cart-alert-content">
                    <strong class="cart-alert-title">Error al actualizar</strong>
                    <p class="cart-alert-message">${escapeHtml(error.message)}</p>
                </div>
            </div>`;
    }
}

function escapeHtml(str) {
    if (str == null) return "";
    return String(str)
        .replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;").replace(/'/g, "&#39;");
}