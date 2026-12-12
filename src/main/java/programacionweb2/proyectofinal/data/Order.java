package programacionweb2.proyectofinal.data;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;


@Data
@Table("orders")
public class Order {

    @Id
    private Long id;
    @Column("user_id")
    private Long userId;
    @Column("created_at")
    private LocalDateTime createdAt;
    @Column("shipping_address")
    private String shippingAddress;
    private Status status;


    public enum Status {
        NUEVO,
        PREPARACION,
        ENTREGADO
    }

}
