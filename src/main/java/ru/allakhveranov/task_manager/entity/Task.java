package ru.allakhveranov.task_manager.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.allakhveranov.task_manager.entity.enums.TaskStatus;

@Getter
@NoArgsConstructor
public class Task {
    private int id;
    @Setter
    private String description;
    @Setter
    private TaskStatus status;
    @Setter
    private User user;
}
