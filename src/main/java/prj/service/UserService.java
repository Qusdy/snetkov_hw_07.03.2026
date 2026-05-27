package prj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import prj.dto.CreateUserDto;
import prj.dto.UserDto;
import prj.model.Role;
import prj.model.User;
import prj.repository.RoleRepository;
import prj.repository.UserRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserService {
    private UserRepository userRepositoryJpa;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final SenderMailService senderMailService;

    public UserService(UserRepository userRepositoryJpa, RoleRepository roleRepository, PasswordEncoder passwordEncoder, SenderMailService senderMailService) {
        this.userRepositoryJpa = userRepositoryJpa;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.senderMailService = senderMailService;
    }

    @Transactional(readOnly = true)
    public List<UserDto> getAllUsers() {
//        return userRepositoryJpa.findAll();
        List<User> users = userRepositoryJpa.findAll();
        return users.stream()
                .map(user -> new UserDto(user.getId(), user.getName()))
                .collect(Collectors.toList());
    }

    @Transactional
    public UserDto saveUser(UserDto userDto) {
        User user = new User();
        if (userDto.getId() != null) {
            user.setId(userDto.getId());
        }
        user.setName(userDto.getName());

        User savedUser = userRepositoryJpa.saveAndFlush(user);
        return new UserDto(savedUser.getId(), savedUser.getName());
    }

    @Transactional
    public void updateUser(Long id, String name) {
        User user = userRepositoryJpa.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        user.setName(name);

        User updatedUser = userRepositoryJpa.save(user);
    }

    @Transactional(readOnly = true)
    public UserDto findUserById(Long id) {
        Optional<User> user = userRepositoryJpa.findById(id);
        return user.map(u -> new UserDto(u.getId(), u.getName())).orElse(null);
    }

    @Transactional
    public void deleteUserById(Long id) {
        userRepositoryJpa.deleteById(id);
    }

    @Transactional
    public void registerNewUser(String username, String rawPassword, String email) {
        if (userRepositoryJpa.findByName(username) != null) {
            throw new IllegalArgumentException("Пользователь с таким именем уже существует");
        }

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Роль USER не найдена в БД"));

        User user = new User(username, email, UUID.randomUUID().toString(), passwordEncoder.encode(rawPassword), List.of(userRole));
        user.setEnabled(true);
        userRepositoryJpa.save(user);

//        senderMailService.sendVerificationEmail(user);
    }

    @Transactional
    public boolean verifyUser(String code) {
        Optional<User> userOptional = userRepositoryJpa.findByVerificationCode(code);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (!user.isEnabled()) {
                user.setEnabled(true);
                user.setVerificationCode(null);
                userRepositoryJpa.save(user);
                return true;
            }
        }
        return false;
    }


    @Transactional
    public void registerNewUser(CreateUserDto createUserDto) {
        registerNewUser(createUserDto.email(), createUserDto.password(), createUserDto.email());
    }
}