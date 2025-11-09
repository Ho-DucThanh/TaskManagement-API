package spb.taskmanagement.model.entity;

import jakarta.persistence.*;
import lombok.*;
import spb.taskmanagement.model.Id.TaskTagId;

@Entity
@Table(name = "task_tags")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskTag {

    @EmbeddedId
    private TaskTagId id = new TaskTagId();

//    Liên kết đến Task và Tag thông qua khóa chính phức hợp
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("taskId")
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("tagId")
    @JoinColumn(name = "tag_id", nullable = false)
    private Tag tag;
}
