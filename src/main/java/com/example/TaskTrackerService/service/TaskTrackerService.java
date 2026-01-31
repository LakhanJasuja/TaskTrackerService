package com.example.TaskTrackerService.service;

import java.util.List;

import com.example.TaskTrackerService.model.Task;
import com.example.TaskTrackerService.model.TaskStatus;

public interface TaskTrackerService {
    void addTask(Task task); 
    void updateTask(Integer id, String newDescription);
    void deleteTask(Integer id);
    void markInProgress(Integer id);
    void markDone(Integer id);
    List<Task> listAll();
    List<Task> listByStatus(TaskStatus status);
}