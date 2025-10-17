package ToDoApp.todo_management.service;

import ToDoApp.todo_management.dto.TodoDto;
import ToDoApp.todo_management.entity.Todo;

import java.util.List;

public interface TodoService {
    TodoDto addTodo(TodoDto todoDto);
    TodoDto getTodo(Long id);

    List<TodoDto> getAllTodos();

    TodoDto updateTodo(TodoDto todoDto , Long id);

    void deleteTodo(Long id);

    TodoDto completeTodo(Long id);
    TodoDto inCompleteTodo(Long id);

}
