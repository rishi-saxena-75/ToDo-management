package ToDoApp.todo_management.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class TodoAPIException extends RuntimeException {

    private final HttpStatus status;

    public TodoAPIException(HttpStatus status, String message) {
        super(message);   // ensures getMessage() works
        this.status = status;
    }
}
