package com.example.Todo.service;

import com.example.Todo.model.TodoModel;
import com.example.Todo.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;

    public List<TodoModel> getAllTodos() {
        return todoRepository.findAll();
    }

    public TodoModel createTodo(TodoModel todo) {
        todo.setCompleted(false);
        return todoRepository.save(todo);
    }

    public TodoModel toggleTodo(Long id) {
        TodoModel todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));
        todo.setCompleted(!todo.isCompleted());
        return todoRepository.save(todo);
    }

    public void deleteTodo(Long id) {
        todoRepository.deleteById(id);
    }
}