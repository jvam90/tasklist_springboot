package com.tasklist.domain.dto;

import java.util.List;
import java.util.UUID;

//java já dá getters, construtores, equals, hashcode, mas não setters, pois records não são mutáveis, além de só querer os campos que vão ser
//trafegados
public record TaskListDto(
        UUID id,
        String title,
        String description,
        Integer count,
        Double progress,
        List<TaskDto> tasks) {
}