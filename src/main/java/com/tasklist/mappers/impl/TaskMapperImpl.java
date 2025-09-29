package com.tasklist.mappers.impl;

import org.springframework.stereotype.Component;

import com.tasklist.domain.dto.TaskDto;
import com.tasklist.domain.entities.Task;
import com.tasklist.mappers.TaskMapper;

@Component // marca como um bean e como um candidato a DI
public class TaskMapperImpl implements TaskMapper {

    @Override
    public Task fromDto(TaskDto taskDto) {
        return taskDto == null ? null
                : new Task(taskDto.id(), taskDto.title(), taskDto.description(), taskDto.dueDate(), taskDto.status(),
                        taskDto.priority(), null, null, null);
    }

    @Override
    public TaskDto toDto(Task task) {
        return task == null ? null
                : new TaskDto(task.getId(), task.getTitle(), task.getDescription(), task.getDueDate(),
                        task.getPriority(), task.getStatus());
    }

}
