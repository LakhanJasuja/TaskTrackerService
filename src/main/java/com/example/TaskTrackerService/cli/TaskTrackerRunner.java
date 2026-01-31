package com.example.TaskTrackerService.cli;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.TaskTrackerService.model.Task;
import com.example.TaskTrackerService.model.TaskStatus;
import com.example.TaskTrackerService.service.TaskTrackerService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TaskTrackerRunner implements CommandLineRunner {

    private final TaskTrackerService taskTrackerService;

    @Override
    public void run(String... args) throws Exception {
        if (args.length == 0) {
            System.out.println("No args passed");
            return;
        }
        
        if (args.length < 2) {
            System.out.println("Task type is required");
            return;
        }

        try {
            TaskType taskType = TaskType.fromCommand(args[1]);

            switch (taskType) {
                case ADD -> {
                    if (args.length < 3) {
                        System.out.println("Description is required for add command");
                        return;
                    }
                    Task newTask = new Task();
                    newTask.setDescription(args[2]);
                    taskTrackerService.addTask(newTask);
                }
                case UPDATE -> {
                    if (args.length < 4) {
                        System.out.println("Task ID and description are required for update command");
                        return;
                    }
                    taskTrackerService.updateTask(Integer.parseInt(args[2]), args[3]);
                }
                case DELETE -> {
                    if (args.length < 3) {
                        System.out.println("Task ID is required for delete command");
                        return;
                    }
                    taskTrackerService.deleteTask(Integer.parseInt(args[2]));
                }
                case MARK_IN_PROGRESS -> {
                    if (args.length < 3) {
                        System.out.println("Task ID is required for mark-in-progress command");
                        return;
                    }
                    taskTrackerService.markInProgress(Integer.parseInt(args[2]));
                }
                case MARK_DONE -> {
                    if (args.length < 3) {
                        System.out.println("Task ID is required for mark-done command");
                        return;
                    }
                    taskTrackerService.markDone(Integer.parseInt(args[2]));
                }
                case LIST -> {
                    if (args.length > 2 && args[2] != null && !args[2].isEmpty()) {
                        System.out.println("List of all tasks with status  " +  args[2] + " is : " + 
                            taskTrackerService.listByStatus(TaskStatus.valueOf(args[2].toUpperCase())));
                    } else {
                        System.out.println("List of all tasks is : " + taskTrackerService.listAll());
                    }
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid task type: " + args[1]);
            System.out.println("Valid commands: add, update, delete, mark-in-progress, mark-done, list");
        } 
    }
}