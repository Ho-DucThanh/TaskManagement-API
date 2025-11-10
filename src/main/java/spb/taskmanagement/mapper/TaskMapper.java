package spb.taskmanagement.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import spb.taskmanagement.dto.Task.TaskRequest;
import spb.taskmanagement.dto.Task.TaskResponse;
import spb.taskmanagement.model.entity.Task;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    Task toEntity(TaskRequest taskRequest);
    TaskResponse toResponse(Task task);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromRequest(TaskRequest request, @MappingTarget Task task);
}
