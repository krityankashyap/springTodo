package org.example.todo.services;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.example.todo.repositories.TodoRepository;
import org.example.todo.schema.Todo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository){
        this.todoRepository= todoRepository;
    }

    public List<Todo> getAllTodos(){
        // some algo..

        return todoRepository.findAll();
    }
}
