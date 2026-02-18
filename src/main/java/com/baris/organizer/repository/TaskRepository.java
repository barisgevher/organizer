package com.baris.organizer.repository;

import com.baris.organizer.entity.Task;
import com.baris.organizer.enums.ReminderType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;


@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByActiveTrue();

    List<Task> findByReminderTypeAndActiveTrue(ReminderType reminderType);

    List<Task> findByReminderTimeBetweenAndActiveTrue(
            LocalDateTime start,
            LocalDateTime end
    );

}
