package exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice
public class GlobalExceptionHandler {

    public ResponseEntity<ExpenseNotFoundException> handleExpenseNotFoundException(ExpenseNotFoundException ex) {
        return null;
    }
}
