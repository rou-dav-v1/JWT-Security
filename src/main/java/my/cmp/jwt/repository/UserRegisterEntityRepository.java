package my.cmp.jwt.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import my.cmp.jwt.entity.UserRegisterEntity;

@Repository
public interface UserRegisterEntityRepository extends JpaRepository<UserRegisterEntity, Long>{

	Optional<UserRegisterEntity> findByUsername(String name);
}
