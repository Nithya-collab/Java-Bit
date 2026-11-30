package com.nithyacollab.taskflow.taskflow_backend.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class TaskTest {
  
    @Test 
    void newTaskShouldStartWithTodoStatus(){
         Task task = new Task("python", "Learn Tuple in python");
         assertEquals(TaskStatus.TODO, task.getStatus());
    }

    @Test 
    void shouldRejectWithNullTitle(){
        assertThrows(IllegalArgumentException.class,()-> new Task(null,"Learn Tuple in python"));
    }

    @Test 
    void shouldRejectWithEmptyTitle(){
        assertThrows(IllegalArgumentException.class,()-> new Task("", "Learn Java"));
    }

    @Test 
    void shouldRejectWithBlankTitle(){
        assertThrows(IllegalArgumentException.class,()-> new Task("  ", "Learn Java"));
    }
}
