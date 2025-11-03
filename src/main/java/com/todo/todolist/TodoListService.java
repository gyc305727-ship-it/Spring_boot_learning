package com.todo.todolist;

import java.util.List;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class TodoListService {

    private final TodoRepository todoRepository;

    // 构造函数：Spring 自动注入 TodoRepository
    public TodoListService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    // 方法1：添加任务
    public TodoItem addTask(TodoItem item) {
        // 如果用户没有设置 completed，默认设为 false
        if (item.getCompleted() == null) {
            item.setCompleted(false);
        }
        // 调用 Repository 保存到数据库，返回保存后的对象（带 ID）
        return todoRepository.save(item);
    }

    // 方法2：获取所有任务
    public List<TodoItem> getAll() {
        // 调用 Repository 的 findAll() 方法，返回所有任务
        return todoRepository.findAll();
    }

    // 方法3：更新任务
    public TodoItem updateTask(Long id, TodoItem item) {
        // 找不到时抛出异常，由全局异常处理器统一处理
        TodoItem taskToUpdate = todoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("找不到 ID 为 " + id + " 的任务"));

        taskToUpdate.setTitle(item.getTitle());
        taskToUpdate.setCompleted(item.getCompleted());
        return todoRepository.save(taskToUpdate);
    }

    // 方法4：删除任务
    public void deleteTask(Long id) {
        // 先检查任务是否存在
        if (!todoRepository.existsById(id)) {
            // 如果不存在，抛出异常
            throw new EntityNotFoundException("找不到 ID 为 " + id + " 的任务");
        }
        // 调用 Repository 的 deleteById() 方法删除
        todoRepository.deleteById(id);
    }
}
