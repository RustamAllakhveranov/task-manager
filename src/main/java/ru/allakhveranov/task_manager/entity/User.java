package ru.allakhveranov.task_manager.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
public class User {
    private int id;
    private String username;
    private List<Task> tasks;

    public void addTask(Task task){
        tasks.add(task);
    }
}
