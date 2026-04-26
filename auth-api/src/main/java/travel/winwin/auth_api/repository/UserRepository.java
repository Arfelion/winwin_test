package travel.winwin.auth_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import travel.winwin.auth_api.model.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByEmail(String email);
}
