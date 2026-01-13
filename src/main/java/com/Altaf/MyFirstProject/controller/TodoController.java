package com.Altaf.MyFirstProject.controller;

import com.Altaf.MyFirstProject.DTO.TodoRequestDto;
import com.Altaf.MyFirstProject.DTO.TodoResponseDto;
import com.Altaf.MyFirstProject.entity.Todo;
import com.Altaf.MyFirstProject.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
public class TodoController {

    public final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }


    @GetMapping
    public List<TodoResponseDto> getAll() {
        return todoService.getAll();
    }

    @PostMapping
    public Todo createTodo(@RequestBody TodoRequestDto requestDto) {
        return todoService.createTodo(requestDto);
    }
}
