package cl.portafolio.ecommerce.service;

import cl.portafolio.ecommerce.dto.RegisterForm;
import cl.portafolio.ecommerce.model.Role;
import cl.portafolio.ecommerce.model.User;
import cl.portafolio.ecommerce.repository.UserRepository;
import java.util.Set;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    public User registerClient(RegisterForm form) {
        User user = new User();
        user.setFullName(form.getFullName());
        user.setEmail(form.getEmail().toLowerCase().trim());
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        user.setRoles(Set.of(Role.ROLE_CLIENT));
        return userRepository.save(user);
    }
}
