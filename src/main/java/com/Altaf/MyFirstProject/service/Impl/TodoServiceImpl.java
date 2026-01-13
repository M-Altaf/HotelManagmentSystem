package com.Altaf.MyFirstProject.service.Impl;

import com.Altaf.MyFirstProject.DTO.TodoRequestDto;
import com.Altaf.MyFirstProject.DTO.TodoResponseDto;
import com.Altaf.MyFirstProject.entity.Todo;
import com.Altaf.MyFirstProject.repository.TodoRepository;
import com.Altaf.MyFirstProject.service.TodoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoServiceImpl implements TodoService{

    private final TodoRepository todoRepository;

    public TodoServiceImpl(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }


    public List<TodoResponseDto> getAll() {
        return todoRepository.findAll() // returns List<Todo>
                .stream()
                .map(todo -> {
                    TodoResponseDto dto = new TodoResponseDto();
                    dto.setName(todo.getName());
                    return dto;
                })
                .toList();
    }


    @Override
    public Todo createTodo(TodoRequestDto requestDto) {
        Todo newTodo = new Todo();
        newTodo.setName(requestDto.getName());
        newTodo.setStatus(requestDto.getStatus());
        return todoRepository.save(newTodo);
    }
    }
