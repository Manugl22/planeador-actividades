package co.mguetio.planeador_actividades.service;

import java.util.List;
import java.util.Optional;

import co.mguetio.planeador_actividades.models.entities.User;

public interface UserService {

    List<User> findAll();
    Optional<User> findById(Long id);
    User createUser(User user);
    Optional<User> updateUser(Long id, User user);
    boolean delete(Long id);
}
