package com.example.demo.test.todo.dto;

import com.example.demo.test.todo.Todo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class TodoService {
    private final TodoRepository todoRepository;
    public TodoDTO create(TodoDTO todoDTO) {
        Todo todo=Todo.builder()

                .title(todoDTO.getTitle())
                .completed(todoDTO.getCompleted())
        .build();
        Todo saveTodo = todoRepository.save(todo);
        return TodoDTO.builder()
                .id(saveTodo.getId())
                .title(saveTodo.getTitle())
                .completed(saveTodo.getCompleted())
                .build();

    }
    public List<TodoDTO> findAll() {
        return todoRepository.findAll().stream().
                map(todo->TodoDTO.builder()
                        .id(todo.getId())
                        .title(todo.getTitle())
                        .completed(todo.getCompleted())
                        .build()).toList();
    }
    public void delete(Long id){
        todoRepository.deleteById(id);
    }

    public TodoDTO update(Long id, TodoDTO todoDTO) {
        Todo todo=todoRepository.findById(id).orElse(null);
        if(todoDTO.getTitle()!=null){
            todo.setTitle(todoDTO.getTitle());
        }
        if(todoDTO.getCompleted()!=null){
            todo.setCompleted(todoDTO.getCompleted());
        }
        Todo saveTodo=todoRepository.save(todo);
        return TodoDTO.builder()
                .id(saveTodo.getId())
                .title(saveTodo.getTitle())
                .completed(saveTodo.getCompleted())
                .build();
    }
}
