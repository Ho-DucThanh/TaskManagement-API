package spb.taskmanagement.service.Task;

import spb.taskmanagement.dto.Task.TaskRequest;
import spb.taskmanagement.dto.Task.TaskResponse;

import java.util.List;

public interface TaskService {
    TaskResponse createTask(TaskRequest request);
    TaskResponse updateTask(Integer id, TaskRequest request);
    void deleteTask(Integer id);
    List<TaskResponse> getAllTasks();
    TaskResponse getTaskById(Integer id);
}
