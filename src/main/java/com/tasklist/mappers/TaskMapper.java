package com.tasklist.mappers;

import com.tasklist.domain.dto.TaskDto;
import com.tasklist.domain.entities.Task;

public interface TaskMapper {
    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
