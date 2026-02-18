package com.baris.organizer.service;


import com.baris.organizer.dto.request.TaskRequest;
import com.baris.organizer.dto.response.TaskResponse;
import com.baris.organizer.entity.Task;
import com.baris.organizer.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskResponse createTask(TaskRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setReminderTime(request.getReminderTime());
        task.setEventTime(request.getEventTime());
        task.setReminderType(request.getReminderType());
        task.setCronExpression(request.getCronExpression());

        Task saved = taskRepository.save(task);
        return toResponse(saved);
    }

    public List<TaskResponse> getAllTasks() {
        return taskRepository.findByActiveTrue()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public TaskResponse getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task bulunamadı: " + id));
        return toResponse(task);
    }

    public TaskResponse updateTask(Long id, TaskRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task bulunamadı: " + id));

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setReminderTime(request.getReminderTime());
        task.setEventTime(request.getEventTime());
        task.setReminderType(request.getReminderType());
        task.setCronExpression(request.getCronExpression());

        return toResponse(taskRepository.save(task));
    }

    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task bulunamadı: " + id));
        task.setActive(false);
        taskRepository.save(task);
    }

    private TaskResponse toResponse(Task task) {
        TaskResponse response = new TaskResponse();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setReminderTime(task.getReminderTime());
        response.setEventTime(task.getEventTime());
        response.setReminderType(task.getReminderType());
        response.setActive(task.isActive());
        response.setCreatedAt(task.getCreatedAt());
        return response;
    }

}
