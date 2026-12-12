package programacionweb2.proyectofinal.repository;

import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import programacionweb2.proyectofinal.data.Product;

public interface ProductRepository extends CrudRepository<Product, Long> {

    @Modifying
    @Query("""
        UPDATE products
        SET stock = stock - :qty
        WHERE id = :id AND stock >= :qty
        """)
    int decrementStock(@Param("id") Long id, @Param("qty") int qty);
}

