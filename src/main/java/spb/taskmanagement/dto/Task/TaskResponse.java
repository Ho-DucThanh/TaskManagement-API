package spb.taskmanagement.dto.Task;

import lombok.*;
import spb.taskmanagement.model.Enum.Task_Priority;
import spb.taskmanagement.model.Enum.Task_Status;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskResponse {
    private Integer id;
    private String title;
    private String description;
    private Task_Status status;
    private Task_Priority priority;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
