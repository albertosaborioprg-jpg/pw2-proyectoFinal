package programacionweb2.proyectofinal.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import programacionweb2.proyectofinal.data.User;
import programacionweb2.proyectofinal.repository.UserRepository;


import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor injection of UserRepository
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<User> authenticate(String username) {
        if (username == null || username.trim().isEmpty()) {
            return Optional.empty();
        }
        return userRepository.findByUsername(username.trim());
    }

    //Este metodo no se usa en el proyecto, pero como es para crear usuario lo voy a dejar
    public User createUser(User user) {
        user.setCreatedAt(LocalDateTime.now());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    //Este metodo no se usa en el proyecto, pero como es para borrar usuario lo voy a dejar
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

}

