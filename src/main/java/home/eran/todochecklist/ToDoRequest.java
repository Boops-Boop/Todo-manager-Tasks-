package home.eran.todochecklist;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;
@Data
public class ToDoRequest {
    private String text;
    private LocalDate targetDate;
    private Short priority;
}
