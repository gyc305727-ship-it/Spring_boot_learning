package com.todo.todolist;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class TodoItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // 任务id
    
    @NotBlank(message = "标题不能为空")
    private String title;  // 任务标题
    
    private Boolean completed;  // 完成情况
    
    // 无参构造函数
    public TodoItem() {
    }
    
    // 有参构造函数
    public TodoItem(String title, Boolean completed) {
        this.title = title;
        this.completed = completed;
    }
    
    // Getter and Setter
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public Boolean getCompleted() {
        return completed;
    }
    
    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }
}
