package com.developer.test.service;

import java.io.File;

import com.developer.test.model.Task;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;

class DataStoreTest {

    private DataStore dataStore;

    @BeforeEach
    void setUp() {
        dataStore = new DataStore();
        dataStore.setFilePath("test_data.json"); 
        dataStore.init(); 
    }

    @AfterEach
    void tearDown() {
        File file = new File("test_data.json");
        if (file.exists()) {
            file.delete();
        }
    }

    @Test
    void testAddTask_GeneratesIdAndSaves() {
        Task newTask = new Task(0, "JUnit", "pending", 1);

        Task savedTask = dataStore.addTask(newTask);

        assertNotNull(savedTask, "Savetask cant be null");
        assertTrue(savedTask.getId() > 0, "ID should be generated and greater than 0");
        assertEquals("JUnit", savedTask.getTitle());
    }

    @Test
    void testUpdateTaskPartial_UpdatesOnlyProvidedFields() {

        Task baseTask = dataStore.addTask(new Task(0, "Original Task", "pending", 1));
        int taskId = baseTask.getId();

        Task updates = new Task();
        updates.setStatus("completed"); 

        Task updatedTask = dataStore.updateTaskPartial(taskId, updates);

        assertNotNull(updatedTask);
        assertEquals("completed", updatedTask.getStatus(), "status should be updated to 'completed'");
        assertEquals("Original Task", updatedTask.getTitle(), "title should remain unchanged");
        assertEquals(1, updatedTask.getUserId(), "user ID should remain unchanged");
    }

    @Test
    void testUpdateTaskPartial_ReturnsNullIfNotFound() {

        Task updates = new Task();
        updates.setStatus("in-progress");

        Task result = dataStore.updateTaskPartial(9999, updates);

        // Assert
        assertNull(result, "Should return null for non-existent task");
    }

    @Test
    void testUpdateTask_NonExistentId_ReturnsNull() {

        Task updates = new Task();
        updates.setTitle("New Title");

        Task result = dataStore.updateTaskPartial(999, updates);

        assertNull(result, "Updating a non-existent task should return null");
    }

    @Test
    void testAddTask_EmptyTitle_ShouldBeHandled() {

        Task emptyTask = new Task(0, "   ", "pending", 1);

        Task savedTask = dataStore.addTask(emptyTask);

        assertNotNull(savedTask.getId());
        assertEquals("   ", savedTask.getTitle()); 
    }
}