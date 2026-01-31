package com.example.TaskTrackerService.repository;

import java.util.List;
import com.example.TaskTrackerService.model.Task;


public interface TaskTrackerRepository {
    List<Task> findAll();
    void saveAll(List<Task> allTasks);
}
