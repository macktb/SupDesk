package ml.supmanagement.desktopapp.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Mack_TB
 * @since 06/09/2023
 * @version 1.0.1
 */

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task addTask(String name) {
        Task task = new Task(name);
        return taskRepository.save(task);
    }
}
