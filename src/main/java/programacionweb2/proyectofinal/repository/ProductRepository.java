package programacionweb2.proyectofinal.repository;

import org.springframework.data.repository.CrudRepository;
import programacionweb2.proyectofinal.data.Product;

public interface ProductRepository extends CrudRepository<Product, Long> {

}

