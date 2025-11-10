package spb.taskmanagement.service.Task;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import spb.taskmanagement.dto.Task.TaskRequest;
import spb.taskmanagement.dto.Task.TaskResponse;
import spb.taskmanagement.mapper.TaskMapper;
import spb.taskmanagement.model.entity.Task;
import spb.taskmanagement.repository.TaskRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TaskServiceImpl implements  TaskService{

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    @Override
    public TaskResponse createTask(TaskRequest request) {
        Task task = taskMapper.toEntity(request);
        return taskMapper.toResponse(taskRepository.save(task));
    }

    @Override
    public TaskResponse updateTask(Integer id, TaskRequest request) {
        Task task = taskRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Task not found"));
        taskMapper.updateEntityFromRequest(request, task);
        return taskMapper.toResponse(taskRepository.save(task));
    }

    @Override
    public void deleteTask(Integer id) {
        taskRepository.deleteById(id);
    }

    @Override
    public List<TaskResponse> getAllTasks() {
        return taskRepository.findAll().stream().map(taskMapper::toResponse).toList();
    }

    @Override
    public TaskResponse getTaskById(Integer id) {
        Task task = taskRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Task not found"));
        return taskMapper.toResponse(task);
    }
}
