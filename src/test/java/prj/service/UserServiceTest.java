package prj.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import prj.dto.CreateUserDto;
import prj.dto.UserDto;
import prj.model.Role;
import prj.model.User;
import prj.repository.RoleRepository;
import prj.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepositoryJpa;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private SenderMailService senderMailService;

    @InjectMocks
    private UserService userService;

    private User testUser;
    private Role userRole;

    @BeforeEach
    void setUp() {
        userRole = new Role();
        userRole.setId(1L);
        userRole.setName("ROLE_USER");

        testUser = new User();
        testUser.setId(1L);
        testUser.setName("testuser");
        testUser.setEmail("test@example.com");
        testUser.setPassword("encodedPassword");
        testUser.setEnabled(false);
        testUser.setVerificationCode(UUID.randomUUID().toString());
        testUser.setRoles(List.of(userRole));
    }

    @Test
    void getAllUsers_ShouldReturnListOfUserDtos() {
        when(userRepositoryJpa.findAll()).thenReturn(List.of(testUser));

        List<UserDto> result = userService.getAllUsers();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(1L);
        assertThat(result.get(0).getName()).isEqualTo("testuser");
        verify(userRepositoryJpa).findAll();
    }

    @Test
    void getAllUsers_WhenNoUsers_ShouldReturnEmptyList() {
        when(userRepositoryJpa.findAll()).thenReturn(List.of());

        List<UserDto> result = userService.getAllUsers();

        assertThat(result).isEmpty();
        verify(userRepositoryJpa).findAll();
    }

    @Test
    void saveUser_ShouldCreateNewUser() {
        UserDto userDto = new UserDto();
        userDto.setName("newuser");

        User savedUser = new User();
        savedUser.setId(2L);
        savedUser.setName("newuser");

        when(userRepositoryJpa.saveAndFlush(any(User.class))).thenReturn(savedUser);

        UserDto result = userService.saveUser(userDto);

        assertThat(result.getId()).isEqualTo(2L);
        assertThat(result.getName()).isEqualTo("newuser");
        verify(userRepositoryJpa).saveAndFlush(any(User.class));
    }

    @Test
    void saveUser_ShouldUpdateExistingUser() {
        UserDto userDto = new UserDto();
        userDto.setId(1L);
        userDto.setName("updateduser");

        User existingUser = new User();
        existingUser.setId(1L);
        existingUser.setName("oldname");

        when(userRepositoryJpa.saveAndFlush(any(User.class))).thenReturn(existingUser);

        UserDto result = userService.saveUser(userDto);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("oldname");
        verify(userRepositoryJpa).saveAndFlush(any(User.class));
    }

    @Test
    void updateUser_ShouldUpdateExistingUser() {
        when(userRepositoryJpa.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepositoryJpa.save(any(User.class))).thenReturn(testUser);

        userService.updateUser(1L, "updatedname");

        assertThat(testUser.getName()).isEqualTo("updatedname");
        verify(userRepositoryJpa).findById(1L);
        verify(userRepositoryJpa).save(testUser);
    }

    @Test
    void updateUser_WhenUserNotFound_ShouldThrowException() {
        when(userRepositoryJpa.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.updateUser(999L, "newname"))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("User not found with id: 999");
    }

    @Test
    void findUserById_ShouldReturnUserDto() {
        when(userRepositoryJpa.findById(1L)).thenReturn(Optional.of(testUser));

        UserDto result = userService.findUserById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("testuser");
    }
}