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
public class TaskRequest {
    private String title;
    private String description;
    private Task_Status status;
    private Task_Priority priority;
    private LocalDateTime dueDate;
    private Integer createdById;
    private Integer assignedToId;
}
