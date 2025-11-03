package com.todo.todolist;

import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
//告诉 Spring 这个类是用来处理 HTTP 请求的控制器
//并且返回的数据会自动转成 JSON 格式
//这样前端就可以直接使用 JSON 数据进行交互
@CrossOrigin(origins = "*")
//演示用途允许所有来源访问，生产环境请按域名精确配置，避免安全风险
@RequestMapping("/api/todos")
//告诉 Spring 这个类处理的路径是 /api/todos
//这样前端就可以通过 /api/todos 访问这个控制器
public class TodoController {
    private final TodoListService todoListService;

    public TodoController(TodoListService todoListService){
        this.todoListService = todoListService;
    }

    @PostMapping
    public TodoItem add(@Valid @RequestBody TodoItem item){
        //调用Service添加任务
        return todoListService.addTask(item);
    }

    @GetMapping
    public List<TodoItem> all(){
        //调用Service获取所有任务
        return todoListService.getAll();
    }

    @PutMapping("/{id}")
    public TodoItem update(@PathVariable Long id, @Valid @RequestBody TodoItem item){
        //调用Service更新任务
        return todoListService.updateTask(id, item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        //调用Service删除任务
        todoListService.deleteTask(id);
    }
}
