package co.mguetio.planeador_actividades.service;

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
    public User save(User user) {
       return userRepository.save(user);
    }

    @Transactional
    @Override
    public void delete(Long id) {
       Optional <User> userOptional = userRepository.findById(id);
       userOptional.ifPresent(userDb ->{
            userRepository.delete(userDb);
        });
    }

}
