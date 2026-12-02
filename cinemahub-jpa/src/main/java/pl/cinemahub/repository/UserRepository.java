package pl.cinemahub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.cinemahub.model.User;
import java.util.Optional;

/**
 * Repozytorium Spring Data JPA dla encji User.
 * Udostępnia podstawowe operacje CRUD oraz wyszukiwanie użytkownika po nazwie konta.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long>{
    /**
     * Wyszukuje użytkownika w bazie po jego unikalnym loginie username.
     */
    Optional<User> findByUsername(String username);
}
