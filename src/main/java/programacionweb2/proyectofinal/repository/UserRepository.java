package programacionweb2.proyectofinal.repository;

import org.springframework.data.repository.CrudRepository;
import programacionweb2.proyectofinal.data.User;

import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Long> {

    Optional<User> findByUsername(String username);
}
