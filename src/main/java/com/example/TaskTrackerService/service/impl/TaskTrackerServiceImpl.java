package com.example.TaskTrackerService.service.impl;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.TaskTrackerService.model.Task;
import com.example.TaskTrackerService.model.TaskStatus;
import com.example.TaskTrackerService.repository.TaskTrackerRepository;
import com.example.TaskTrackerService.service.TaskTrackerService;

import lombok.RequiredArgsConstructor;


@Component
@RequiredArgsConstructor
public class TaskTrackerServiceImpl implements TaskTrackerService {

    private final TaskTrackerRepository taskTrackerRepository;


    @Override
    public void addTask(Task task) {
        List<Task> allTasks = taskTrackerRepository.findAll();

        task.setStatus(TaskStatus.TODO);
        task.setCreatedAt(LocalDateTime.now());

        final Task lastTask = allTasks.stream().max(Comparator.comparingInt(Task::getId)).orElse(null);
        
        if (lastTask == null) {
            task.setId(Integer.valueOf(1));
        } else {
            task.setId(lastTask.getId() + 1);
        }

        allTasks.add(task);
        taskTrackerRepository.saveAll(allTasks);
    }

    @Override
    public void updateTask(Integer id, String newDescription) {
        List<Task> allTasks = taskTrackerRepository.findAll();
        final Optional<Task> task = allTasks.stream()
            .filter(t -> t.getId() == id)
            .findFirst();

        if (!task.isPresent()) {
            System.out.println("No task with " + id + " is present");
            return;
        }

        task.get().setDescription(newDescription);
        task.get().setUpdatedAt(LocalDateTime.now());
        taskTrackerRepository.saveAll(allTasks);
    }

    @Override
    public void deleteTask(Integer id) {
        List<Task> allTasks = taskTrackerRepository.findAll();
        final Optional<Task> task = allTasks.stream()
            .filter(t -> t.getId() == id)
            .findFirst();

        if (!task.isPresent()) {
            System.out.println("No task with " + id + " is present");
            return;
        }

        allTasks.removeIf(t -> t.equals(task.get()));
        taskTrackerRepository.saveAll(allTasks);  
    }

    @Override
    public void markInProgress(Integer id) {
        List<Task> allTasks = taskTrackerRepository.findAll();
        final Optional<Task> task = allTasks.stream()
            .filter(t -> t.getId() == id)
            .findFirst();

        if (!task.isPresent()) {
            System.out.println("No task with " + id + " is present");
            return;
        }

        task.get().setStatus(TaskStatus.IN_PROGRESS);
        task.get().setUpdatedAt(LocalDateTime.now());
        taskTrackerRepository.saveAll(allTasks);  
    }

    @Override
    public void markDone(Integer id) {
        List<Task> allTasks = taskTrackerRepository.findAll();
        final Optional<Task> task = allTasks.stream()
            .filter(t -> t.getId() == id)
            .findFirst();

        if (!task.isPresent()) {
            System.out.println("No task with " + id + " is present");
            return;
        }

        task.get().setStatus(TaskStatus.DONE);
        task.get().setUpdatedAt(LocalDateTime.now());
        taskTrackerRepository.saveAll(allTasks);  
    }

    @Override
    public List<Task> listAll() {
        return taskTrackerRepository.findAll();
    }

    @Override
    public List<Task> listByStatus(TaskStatus status) {
        List<Task> allTasks = taskTrackerRepository.findAll();

        return allTasks.stream()
                        .filter(t -> status.equals(t.getStatus()))
                        .collect(Collectors.toList());
    }






    

    
    
}
