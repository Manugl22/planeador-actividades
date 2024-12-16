package co.mguetio.planeador_actividades.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.mguetio.planeador_actividades.models.entities.User;
@Repository
public interface UserRepository extends JpaRepository<User, Long>{

}
