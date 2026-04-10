package com.developer.test.service;

import com.developer.test.model.Task;
import com.developer.test.model.User;
import com.developer.test.dto.StatsResponse;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import javax.annotation.PostConstruct;
import java.io.File;
import java.io.IOException;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class DataStore {
    private final ConcurrentHashMap<Integer, User> users = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Integer, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicInteger nextUserId = new AtomicInteger(1);
    private final AtomicInteger nextTaskId = new AtomicInteger(1);

    private final ObjectMapper mapper = new ObjectMapper();
    private final String FILE_PATH = "data.json";

    public static class DatabaseWrapper {
        public ConcurrentHashMap<Integer, User> users = new ConcurrentHashMap<>();
        public ConcurrentHashMap<Integer, Task> tasks = new ConcurrentHashMap<>();
        public int nextUserId;
        public int nextTaskId;
    }

    @PostConstruct
    public void init() {
        File file = new File(FILE_PATH);
        if (file.exists()) {
            try {
                DatabaseWrapper db = mapper.readValue(file, DatabaseWrapper.class);
                this.users.putAll(db.users);
                this.tasks.putAll(db.tasks);
                this.nextUserId.set(db.nextUserId);
                this.nextTaskId.set(db.nextTaskId);
                System.out.println(">>> Base de datos cargada exitosamente desde " + FILE_PATH);
            } catch (IOException e) {
                System.err.println("Error al cargar data.json: " + e.getMessage());
            }
        } else {
            seedData();
            saveToDisk();
            System.out.println(">>> Archivo data.json creado por primera vez.");
        }
    }

    private void seedData() {
        users.put(1, new User(1, "John Doe", "john@example.com", "developer"));
        users.put(2, new User(2, "Jane Smith", "jane@example.com", "designer"));
        users.put(3, new User(3, "Bob Johnson", "bob@example.com", "manager"));

        tasks.put(1, new Task(1, "Implement authentication", "pending", 1));
        tasks.put(2, new Task(2, "Design user interface", "in-progress", 2));
        tasks.put(3, new Task(3, "Review code changes", "completed", 3));

        nextUserId.set(4);
        nextTaskId.set(4);
    }

    private void saveToDisk() {
        try {
            DatabaseWrapper db = new DatabaseWrapper();
            db.users = this.users;
            db.tasks = this.tasks;
            db.nextUserId = this.nextUserId.get();
            db.nextTaskId = this.nextTaskId.get();
            
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(FILE_PATH), db);
        } catch (IOException e) {
            System.err.println("Error al guardar en data.json: " + e.getMessage());
        }
    }

    public List<User> getUsers() {
        return new ArrayList<>(users.values());
    }

    public User getUserById(int id) {
        return users.get(id);
    }

    public List<Task> getTasks(String status, String userId) {
        List<Task> allTasks = new ArrayList<>(tasks.values());
        
        return allTasks.stream()
                .filter(task -> {
                    boolean matchStatus = status == null || status.isEmpty() || task.getStatus().equals(status);
                    boolean matchUserId = userId == null || userId.isEmpty() || 
                            task.getUserId() == Integer.parseInt(userId);
                    return matchStatus && matchUserId;
                })
                .collect(Collectors.toList());
    }

    public StatsResponse getStats() {
        StatsResponse stats = new StatsResponse();
        stats.getUsers().setTotal(users.size());
        stats.getTasks().setTotal(tasks.size());
        
        for (Task task : tasks.values()) {
            switch (task.getStatus()) {
                case "pending":
                    stats.getTasks().setPending(stats.getTasks().getPending() + 1);
                    break;
                case "in-progress":
                    stats.getTasks().setInProgress(stats.getTasks().getInProgress() + 1);
                    break;
                case "completed":
                    stats.getTasks().setCompleted(stats.getTasks().getCompleted() + 1);
                    break;
            }
        }
        
        return stats;
    }

    public User addUser(User newUser) {
        int id = nextUserId.getAndIncrement();
        newUser.setId(id);
        users.put(id, newUser);
        saveToDisk();
        return newUser;
    }

    public Task addTask(Task newTask) {
        int id = nextTaskId.getAndIncrement();
        newTask.setId(id);
        tasks.put(id, newTask);
        saveToDisk();
        return newTask;
    }
    public Task updateTaskPartial(int taskId, Task updates) {
        Task existingTask = tasks.get(taskId);
        
        if (existingTask == null) {
            return null; 
        }

        if (updates.getTitle() != null) {
            existingTask.setTitle(updates.getTitle());
        }
        
        if (updates.getStatus() != null) {
            existingTask.setStatus(updates.getStatus());
        }

        if (updates.getUserId() > 0) { 
            existingTask.setUserId(updates.getUserId());
        }

        saveToDisk();
         
        return existingTask;
    }
}
