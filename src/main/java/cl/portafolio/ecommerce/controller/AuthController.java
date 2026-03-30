package cl.portafolio.ecommerce.controller;

import cl.portafolio.ecommerce.dto.RegisterForm;
import cl.portafolio.ecommerce.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String login(Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            return "redirect:/";
        }
        return "login";
    }

    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("registerForm", new RegisterForm());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("registerForm") RegisterForm form,
                           BindingResult result,
                           Model model) {
        if (!form.passwordsMatch()) {
            result.rejectValue("confirmPassword", "password.mismatch", "Las contraseñas no coinciden");
        }
        if (userService.emailExists(form.getEmail())) {
            result.rejectValue("email", "email.exists", "Ese correo ya está registrado");
        }
        if (result.hasErrors()) {
            return "register";
        }
        userService.registerClient(form);
        model.addAttribute("successMessage", "Cuenta creada correctamente. Ya puedes iniciar sesión.");
        model.addAttribute("registerForm", new RegisterForm());
        return "register";
    }
}
