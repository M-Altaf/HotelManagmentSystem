package com.Altaf.MyFirstProject.service;

import com.Altaf.MyFirstProject.DTO.TodoRequestDto;
import com.Altaf.MyFirstProject.DTO.TodoResponseDto;
import com.Altaf.MyFirstProject.entity.Todo;

import java.util.List;

public interface TodoService {
    List<TodoResponseDto> getAll();

    Todo createTodo(TodoRequestDto requestDto);
}
