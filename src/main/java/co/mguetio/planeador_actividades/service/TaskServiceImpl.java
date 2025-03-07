package co.mguetio.planeador_actividades.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.mguetio.planeador_actividades.models.entities.Task;
import co.mguetio.planeador_actividades.repository.TaskRepository;

@Service
public class TaskServiceImpl implements TaskService{
    @Autowired
    private TaskRepository taskRepository;

    @Transactional(readOnly = true)
    @Override
    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Task> findById(Long id) {
        return taskRepository.findById(id);
    }

    @Transactional
    @Override
    public Task save(Task task) {
        return taskRepository.save(task);
    }

    @Transactional
    @Override
    public Task update(Long id, Task task) {
        return taskRepository.findById(id)
                .map(existingTask -> {
                    existingTask.setTitle(task.getTitle());
                    existingTask.setDescription(task.getDescription());
                    existingTask.setStatus(task.isStatus());

                    // Asegurar que el usuario no se cambie accidentalmente
                    if (task.getUser() != null && task.getUser().getId() != null) {
                        existingTask.setUser(task.getUser());
                    }

                    return taskRepository.save(existingTask);
                }).orElseThrow(() -> new RuntimeException("Task not found with id " + id));
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
        } else {
            throw new RuntimeException("Task not found with id " + id);
        }
    }
}
