package spb.taskmanagement.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import spb.taskmanagement.model.Enum.Task_Priority;
import spb.taskmanagement.model.Enum.Task_Status;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "tasks")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Task_Status status;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority", nullable = false)
    private Task_Priority priority;

    @Column(name = "due_date")
    private LocalDateTime dueDate;

    @Column(name = "created_by", nullable = false, insertable = false, updatable = false)
    private Integer createdById;

    @Column(name = "assigned_to", insertable = false, updatable = false)
    private Integer assignedToId;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

//    Nguời tạo task
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;

//    Người được assign ( giao task)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_to")
    private User assignedTo;

//    Các Tag của Task
    @OneToMany(mappedBy = "task", fetch = FetchType.LAZY)
    private List<TaskTag> taskTags;

//    Các comment thuộc task này
    @OneToMany(mappedBy = "task", fetch = FetchType.LAZY)
    private List<Comment> comments;

//    Các file đính kèm
    @OneToMany(mappedBy = "task", fetch = FetchType.LAZY)
    private List<Attachment> attachments;

}
