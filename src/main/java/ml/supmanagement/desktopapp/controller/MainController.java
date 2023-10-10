package ml.supmanagement.desktopapp.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import ml.supmanagement.desktopapp.model.Task;
import ml.supmanagement.desktopapp.model.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@Component
public class MainController {
    @FXML
    private TextField taskInput;
    @FXML
    private ListView<Task> taskListView;

    private final TaskService taskService;

    @Autowired
    public MainController(TaskService taskService) {
        this.taskService = taskService;
    }

    @FXML
    public void initialize() {
       /* List<Task> tasks = taskService.getAllTasks();
        for (Task task : tasks) {
            taskListView.getItems().add(task.getName());
        }*/
        taskListView.getItems().addAll(taskService.getAllTasks());
    }

    @FXML
    public void addTask() {
        String taskName = taskInput.getText();
        if (!taskName.isEmpty()) {
            Task newTask = taskService.addTask(taskName);
            taskListView.getItems().add(newTask);
            taskInput.clear();
        }
    }
}
