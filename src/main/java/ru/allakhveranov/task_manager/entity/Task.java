package ru.allakhveranov.task_manager.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@NoArgsConstructor
public class Task {
    private int id;
    @Setter
    private String description;
    @Setter
    private User user;
}
