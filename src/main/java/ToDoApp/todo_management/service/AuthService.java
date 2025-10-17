package ToDoApp.todo_management.service;

import ToDoApp.todo_management.dto.LoginDto;
import ToDoApp.todo_management.dto.RegisterDto;

public interface AuthService {
    String register(RegisterDto registerDto);

    String login(LoginDto loginDto);

}
