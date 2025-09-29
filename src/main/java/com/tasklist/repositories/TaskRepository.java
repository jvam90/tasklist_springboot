package com.tasklist.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tasklist.domain.entities.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {
    // jpa só precisa implementar a interface, que ela devolve a implementação, mas
    // podemos por nossos métodos customizados
    List<Task> findByTaskListId(UUID taskListId);

    Optional<Task> findByTaskListIdAndId(UUID taskListId, UUID id);
}
