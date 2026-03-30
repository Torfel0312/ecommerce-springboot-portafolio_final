package cl.portafolio.ecommerce.config;

import cl.portafolio.ecommerce.model.*;
import cl.portafolio.ecommerce.repository.*;
import java.math.BigDecimal;
import java.util.Set;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, ProductRepository productRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            userRepository.save(new User("Administrador", "admin@test.com", passwordEncoder.encode("1234"), Set.of(Role.ROLE_ADMIN)));
            userRepository.save(new User("Cliente Demo", "user@test.com", passwordEncoder.encode("1234"), Set.of(Role.ROLE_CLIENT)));
        }

        if (productRepository.count() == 0) {
            productRepository.save(new Product("Notebook Pro 14", "Equipo ideal para trabajo y estudio con alto rendimiento.", new BigDecimal("899990"), "https://images.unsplash.com/photo-1517336714739-489689fd1ca8?auto=format&fit=crop&w=900&q=80", 8));
            productRepository.save(new Product("Auriculares Wireless", "Audio nítido con cancelación de ruido y gran autonomía.", new BigDecimal("129990"), "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=900&q=80", 25));
            productRepository.save(new Product("Smartwatch Active", "Monitoreo deportivo, notificaciones y batería de larga duración.", new BigDecimal("179990"), "https://images.unsplash.com/photo-1546868871-7041f2a55e12?auto=format&fit=crop&w=900&q=80", 12));
            productRepository.save(new Product("Mouse Ergonómico", "Diseño cómodo para largas jornadas de trabajo.", new BigDecimal("29990"), "https://images.unsplash.com/photo-1527814050087-3793815479db?auto=format&fit=crop&w=900&q=80", 40));
        }
    }
}
