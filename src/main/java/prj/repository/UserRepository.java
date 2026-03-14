package prj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import prj.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    public User findByName(String username);
}
