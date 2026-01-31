package com.example.TaskTrackerService.repository;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.TaskTrackerService.model.Task;

import lombok.RequiredArgsConstructor;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Repository
@RequiredArgsConstructor
public class FileTaskTrackerRepository implements TaskTrackerRepository {

    private static final String FILE_NAME = "tasks.json";

    private final ObjectMapper objectMapper;

    @Override
    public List<Task> findAll() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                return new ArrayList<>();
            }
            return objectMapper.readValue(file, new TypeReference<List<Task>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to read tasks from file", e);
        }
    }

    @Override
    public void saveAll(List<Task> allTasks) {
        try {
            objectMapper.writeValue(new File("tasks.json"), allTasks);
        }
        catch (Exception e) {
            throw new RuntimeException("Failed to write to file with exception : ", e);
        }
    }
    
    
}
