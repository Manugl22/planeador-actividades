package co.mguetio.planeador_actividades.service;

import java.util.List;
import java.util.Optional;

import co.mguetio.planeador_actividades.models.entities.Task;

public interface TaskService {

    List<Task> findAll();

    Optional<Task> findById(Long id);

    Task save(Task task, Long UserId);

    void delete(Long id);

    Task updateStatus(Long taskId, boolean status);
}
