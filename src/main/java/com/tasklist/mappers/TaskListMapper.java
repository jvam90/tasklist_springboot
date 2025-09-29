package com.tasklist.mappers;

import com.tasklist.domain.dto.TaskListDto;
import com.tasklist.domain.entities.TaskList;

public interface TaskListMapper {
    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
