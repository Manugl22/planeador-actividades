package co.mguetio.planeador_actividades.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import co.mguetio.planeador_actividades.models.entities.Task;
import co.mguetio.planeador_actividades.repository.TaskRepository;

public class TaskServiceImpl implements TaskService{
    @Autowired
    TaskRepository taskRepository;

    @Override
    public List<Task> findAll() {
       return taskRepository.findAll();
    }

    @Override
    public Optional<Task> findById(Long id) {
        return taskRepository.findById(id);
    }

    @Override
    public Task save(Task task, Long userId) {
        return taskRepository.save(task);
    }

    @Override
    public void delete(Long id) {
        Optional<Task> taskOptional = taskRepository.findById(id);
        if (taskOptional.isPresent()) {
            taskRepository.deleteById(id);
        }
    }

    @Override
    public Task updateStatus(Long taskId, boolean status) {
        return null;
    }
}
