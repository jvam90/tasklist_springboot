package com.tasklist.domain.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.tasklist.domain.entities.TaskPriority;
import com.tasklist.domain.entities.TaskStatus;

//java já dá getters, construtores, equals, hashcode, mas não setters, pois records não são mutáveis, além de só querer os campos que vão ser
//trafegados
public record TaskDto(
        UUID id,
        String title,
        String description,
        LocalDateTime dueDate,
        TaskPriority priority,
        TaskStatus status) {
}