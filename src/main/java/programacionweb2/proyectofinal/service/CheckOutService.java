package programacionweb2.proyectofinal.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import programacionweb2.proyectofinal.data.Cart;
import programacionweb2.proyectofinal.data.Order;
import programacionweb2.proyectofinal.data.OrderDetails;
import programacionweb2.proyectofinal.data.Product;
import programacionweb2.proyectofinal.exception.CheckOutException;
import programacionweb2.proyectofinal.repository.CartRepository;
import programacionweb2.proyectofinal.repository.OrderDetailsRepository;
import programacionweb2.proyectofinal.repository.OrderRepository;
import programacionweb2.proyectofinal.repository.ProductRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CheckOutService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final OrderDetailsRepository orderDetailsRepository;

    public CheckOutService(CartRepository cartRepository, ProductRepository productRepository, OrderRepository orderRepository, OrderDetailsRepository orderDetailsRepository){
        this.cartRepository= cartRepository;
        this.productRepository= productRepository;
        this.orderRepository= orderRepository;
        this.orderDetailsRepository= orderDetailsRepository;
    }


    /**
     * Procesa la compra de un usuario validando el stock disponible,
     * creando el pedido y vaciando el carrito.
     *
     * @param userId identificador del usuario.
     * @param shippingAddress dirección de envío del pedido.
     * @throws CheckOutException si el carrito está vacío o existe un problema de stock.
     */
    @Transactional
    public void processCheckOut(Long userId, String shippingAddress) {

        // ---------- 1. Leer carrito ----------
        List<Cart> items = cartRepository.findByUserId(userId);
        if (items.isEmpty()) {
            throw new CheckOutException("Tu carrito está vacío.");
        }

        // ---------- 2. Validar stock ----------
        for (Cart ci : items) {
            Product p = productRepository.findById(ci.getProductId())
                    .orElseThrow(() -> new CheckOutException(
                            "Producto no encontrado (id " + ci.getProductId() + ")."));
            if (p.getStock() < ci.getQuantity()) {
                throw new CheckOutException(
                        "Stock insuficiente para '" + p.getName() + "'. " +
                                "Disponible: " + p.getStock() +
                                ", solicitado: " + ci.getQuantity() + ". Borra el producto de tu carrito o vuelve al menu principal para corregir la cantidad solicitada.");
            }
        }

        // ---------- 3. Ingresar informacion del pedido a tabla orders ----------
        Order order = new Order();
        order.setUserId(userId);
        order.setStatus(Order.Status.NUEVO);
        order.setShippingAddress(shippingAddress);
        order.setCreatedAt(LocalDateTime.now());
        order = orderRepository.save(order);

        // ---------- 4. Restar stock de tabla products ----------
        for (Cart ci : items) {
            int affected = productRepository.decrementStock(ci.getProductId(), ci.getQuantity());
            if (affected == 0) {
                throw new CheckOutException(
                        "El stock de un producto cambió mientras procesábamos tu pedido. Intenta de nuevo.");
            }

            // ---------- 5. Ingresar detalles del pedido a tabla order_details ----------
            Product p = productRepository.findById(ci.getProductId()).orElseThrow();
            OrderDetails orderDetails = new OrderDetails();
            orderDetails.setOrderId(order.getId());
            orderDetails.setProductId(p.getId());
            orderDetails.setQuantity(ci.getQuantity());
            orderDetails.setUnitPrice(p.getPrice());
            orderDetailsRepository.save(orderDetails);
        }

        // ---------- 6. Vaciar carrito ----------
        cartRepository.deleteByUserId(userId);
    }
}
