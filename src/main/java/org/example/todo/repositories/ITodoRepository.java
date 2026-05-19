package org.example.todo.repositories;

import org.example.todo.schema.Todo;

import java.util.List;

public interface ITodoRepository {

    List<Todo> findAll();
}
