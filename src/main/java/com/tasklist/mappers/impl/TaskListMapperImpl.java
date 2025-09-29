package com.tasklist.mappers.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.tasklist.domain.dto.TaskListDto;
import com.tasklist.domain.entities.Task;
import com.tasklist.domain.entities.TaskList;
import com.tasklist.domain.entities.TaskStatus;
import com.tasklist.mappers.TaskListMapper;
import com.tasklist.mappers.TaskMapper;

@Component // marca como um bean e como um candidato a DI
public class TaskListMapperImpl implements TaskListMapper {

    private final TaskMapper taskMapper;

    public TaskListMapperImpl(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    @Override
    public TaskList fromDto(TaskListDto taskListDto) {
        return taskListDto == null ? null
                : new TaskList(
                        taskListDto.id(),
                        taskListDto.title(),
                        taskListDto.description(),
                        Optional.ofNullable(taskListDto.tasks())
                                .map(tasks -> tasks.stream()
                                        .map(taskMapper::fromDto)
                                        .toList())
                                .orElse(null),
                        null, null);
    }

    @Override
    public TaskListDto toDto(TaskList taskList) {
        return taskList == null ? null
                : new TaskListDto(taskList.getId(), taskList.getTitle(), taskList.getDescription(),
                        Optional.ofNullable(taskList.getTasks())
                                .map(List::size)
                                .orElse(0),
                        calculateProgress(taskList.getTasks()),
                        Optional.ofNullable(taskList.getTasks())
                                .map(tasks -> tasks.stream().map(taskMapper::toDto).toList()).orElse(null));
    }

    private Double calculateProgress(List<Task> tasks) {
        if (tasks == null) {
            return null;
        }

        long completedListSize = tasks.stream().filter(task -> TaskStatus.CLOSED == task.getStatus()).count();

        return (double) completedListSize / tasks.size();
    }

}
