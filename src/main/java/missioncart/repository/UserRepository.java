package missioncart.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import missioncart.entity.User;



public interface UserRepository extends JpaRepository <User, Long>{

    boolean existsByEmail(String email);

}