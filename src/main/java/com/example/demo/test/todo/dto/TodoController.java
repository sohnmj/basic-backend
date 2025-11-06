package com.example.demo.test.todo.dto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/todos/")
public class TodoController {
    private final TodoService todoService;
    @GetMapping("")
    public ResponseEntity<List<TodoDTO>> getAll() {
        List<TodoDTO> todos=todoService.findAll();
        return ResponseEntity.ok(todos);
    }
    @PostMapping("")
    public ResponseEntity<TodoDTO> create(@RequestBody TodoDTO todoDTO) {
        return ResponseEntity.ok(todoService.create(todoDTO));
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Long> delete(@PathVariable Long id) {
        todoService.delete(id);
        return ResponseEntity.ok(id);
    }
    @PatchMapping("{id}")
    public ResponseEntity<TodoDTO> update(@PathVariable Long id, @RequestBody TodoDTO todoDTO) {
        TodoDTO updateDTO = todoService.update(id, todoDTO);
        return  ResponseEntity.ok(updateDTO);

    }
    @GetMapping("{id}")
    public ResponseEntity<TodoDTO> getById(@PathVariable Long id) {
        TodoDTO byId = todoService.findById(id);
        return  ResponseEntity.ok(byId);
    }
    @PutMapping("{id}")
    public ResponseEntity<TodoDTO>put(@RequestBody TodoDTO todoDTO,@PathVariable Long id) {
        TodoDTO update = todoService.update(id, todoDTO);
        return  ResponseEntity.ok(update);
    }


}
