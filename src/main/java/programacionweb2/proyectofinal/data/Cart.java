package programacionweb2.proyectofinal.data;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Data
@Table("cart")
public class Cart {

    @Id
    private Long id;
    @Column("user_id")
    private Long userId;
    @Column("product_id")
    private Long productId;
    private Integer quantity;
    @Column("added_at")
    private LocalDateTime addedAt;

    public record CartItemDTO(
            Long productId,
            String productName,
            String imageUrl,
            Double price,
            Integer quantity
    ) {}
}
