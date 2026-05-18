package org.example.todo.repositories;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.example.todo.schema.Todo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class TodoRepository {

    private List<Todo> todos= new ArrayList<>(Arrays.asList(
            new Todo("1", "By groceries"),
            new Todo("2", "Buy toys")
    ));

    public List<Todo> findAll(){
        return todos;
    }
}
