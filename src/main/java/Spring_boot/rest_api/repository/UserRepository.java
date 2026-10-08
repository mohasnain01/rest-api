package Spring_boot.rest_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Spring_boot.rest_api.entity.User;
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

}
