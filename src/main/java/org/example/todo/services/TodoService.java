package org.example.todo.services;

import org.example.todo.repositories.ITodoRepository;
import org.example.todo.repositories.InMemoryTodoRepository;
import org.example.todo.schema.Todo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private ITodoRepository iTodoRepository;

    public TodoService(ITodoRepository _itodoRepository){
        this.iTodoRepository= _itodoRepository;
    }

    public List<Todo> getAllTodos(){
        // some algo..

        return iTodoRepository.findAll();
    }
}
