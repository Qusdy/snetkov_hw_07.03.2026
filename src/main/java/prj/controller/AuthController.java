package prj.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import prj.model.Role;
import prj.model.User;
import prj.repository.RoleRepository;
import prj.repository.UserRepository;

import java.util.List;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleRepository repository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = repository;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam(name="username") String username, @RequestParam(name="password") String password) {
        if (userRepository.findByName(username) != null) {
            return "redirect:/register?error";
        }

        User user = new User();
        user.setName(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRoles(List.of(roleRepository.findByName("ROLE_USER").orElseThrow(()->new RuntimeException())));
        userRepository.save(user);

        return "redirect:/login?registered";
    }
}