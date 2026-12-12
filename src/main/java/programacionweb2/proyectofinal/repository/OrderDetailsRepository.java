package programacionweb2.proyectofinal.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import programacionweb2.proyectofinal.data.OrderDetails;


@Repository
public interface OrderDetailsRepository extends CrudRepository<OrderDetails, Long> {


}
