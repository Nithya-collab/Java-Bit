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

    @Test 
    void shouldStartTodoTask(){
        Task task = new Task("python" , "learn tuple in python");
        task.startTask();
        assertEquals(TaskStatus.IN_PROGRESS, task.getStatus());
    }

    @Test 
    void shouldNotStartTaskIfNotInTodoState(){
        Task task = new Task("python" , "learn tuple in python");
        task.startTask();
        assertThrows(IllegalStateException.class, ()-> task.startTask());
    }

    @Test
    void shouldCompleteInProgressTask(){
        Task task = new Task("python" , "learn tuple in python");
        task.startTask();
        task.completeTask();
        assertEquals(TaskStatus.DONE, task.getStatus()); 
    }

    @Test 
    void shouldNotCompleteTaskIfNotInProgressState(){
        Task task = new Task("python" , "learn typle in python");
        assertThrows(IllegalStateException.class, ()-> task.completeTask());
    }

    @Test
    void shouldNotStartDoneTask(){
           Task task = new Task("pthon" , "Learn tuple");
           task.startTask();
           task.completeTask();
           assertThrows(IllegalStateException.class, ()-> task.startTask());

    }
}
