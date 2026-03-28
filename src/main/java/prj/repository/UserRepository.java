package prj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import prj.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByName(String username);
    Optional<User> findByVerificationCode(String code);
}
