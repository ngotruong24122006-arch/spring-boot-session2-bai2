package com.example.session2_bai2.repository;

import com.example.session2_bai2.model.entity.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    private List<Task> tasks = new ArrayList<>();

    public TaskRepository(){
        tasks.add(new Task(1L,"1","1",1,"1"));
        tasks.add(new Task(2L,"11","1",1,"1"));
        tasks.add(new Task(3L,"1","11",4,"1"));
        tasks.add(new Task(4L,"1","1",3,"11"));
        tasks.add(new Task(5L,"1","1",2,"1"));
        tasks.add(new Task(6L,"1","1",1,"12"));
        tasks.add(new Task(7L,"12","21",2,"1"));
        tasks.add(new Task(8L,"1","13",1,"1"));
        tasks.add(new Task(9L,"12","1",4,"13"));
        tasks.add(new Task(10L,"1","1",1,"14"));
    }

    public List<Task> findAll() {
        return tasks;
    }
}
