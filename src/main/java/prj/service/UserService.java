package prj.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import prj.dto.UserDto;
import prj.model.User;
import prj.repository.UserRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(user -> new UserDto(user.getId(), user.getName()))
                .collect(Collectors.toList());
    }
}