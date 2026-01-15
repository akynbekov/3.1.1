package src.main.ProjectWIithBoot.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import src.main.ProjectWIithBoot.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
}
