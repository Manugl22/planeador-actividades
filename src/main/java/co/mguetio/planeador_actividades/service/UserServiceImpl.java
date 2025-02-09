package co.mguetio.planeador_actividades.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.mguetio.planeador_actividades.models.entities.User;
import co.mguetio.planeador_actividades.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
 @Autowired
    private UserRepository userRepository;

    @Transactional(readOnly = true)
    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    @Transactional
    @Override
    public User createUser(User user) {
        if (user.getTasks() == null) {
            user.setTasks(new ArrayList<>()); // Evitar NullPointerException
        }
        user.getTasks().forEach(task -> task.setUser(user)); // Asignar usuario a tareas
        return userRepository.save(user);
    }

    @Transactional
    @Override
    public Optional<User> updateUser(Long id, User user) {
        return userRepository.findById(id).map(existingUser -> {
            existingUser.setName(user.getName());
            existingUser.setLastname(user.getLastname());

            if (user.getTasks() != null) {
                existingUser.getTasks().clear(); // Evitar duplicados
                user.getTasks().forEach(task -> {
                    task.setUser(existingUser);
                    existingUser.getTasks().add(task);
                });
            }

            return userRepository.save(existingUser);
        });
    }

    @Transactional
    @Override
    public boolean delete(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
