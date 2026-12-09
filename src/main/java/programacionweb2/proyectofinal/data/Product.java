package programacionweb2.proyectofinal.data;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Data
@Table("products")
public class Product {
    @Id
    private Long id;
    private String name;
    private String sku;
    private String description;
    @Column("image_url")
    private String imageUrl;
    private BigDecimal price;
    private Integer stock;
    @Column("thumbnail_url")
    private String thumbnailUrl;
    private String dimensions;

}
