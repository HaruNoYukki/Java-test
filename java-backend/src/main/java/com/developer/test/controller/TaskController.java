package com.developer.test.controller;

import com.developer.test.dto.TasksResponse;
import com.developer.test.service.DataStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.developer.test.model.Task;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {
    
    private final DataStore dataStore;
    
    public TaskController(DataStore dataStore) {
        this.dataStore = dataStore;
    }
    
    @GetMapping
    public ResponseEntity<TasksResponse> getTasks(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String userId) {
        List<Task> tasks = dataStore.getTasks(status, userId);
        TasksResponse response = new TasksResponse(tasks, tasks.size());
        return ResponseEntity.ok(response);
    }
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task newTask) {

        Task createdTask = dataStore.addTask(newTask);

        if (createdTask == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(createdTask);

    } 
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable int id, @RequestBody Task updates) {
        
        // Seguimos usando la lógica parcial que ya hicimos
        Task updatedTask = dataStore.updateTaskPartial(id, updates);
        
        if (updatedTask == null) {
            return ResponseEntity.notFound().build(); 
        }

        return ResponseEntity.ok(updatedTask);
    }
}
