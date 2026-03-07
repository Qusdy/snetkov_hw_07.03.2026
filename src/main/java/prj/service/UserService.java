package prj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import prj.dto.UserDto;
import prj.model.User;
import prj.repository.UserRepository;
import prj.repository.UserRepositoryHibernate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
//    private final UserRepositoryHibernate userRepository;
    private UserRepository userRepositoryJpa;

    public UserService(UserRepository repository) {
//        this.userRepository = userRepository;
        this.userRepositoryJpa = repository;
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
}