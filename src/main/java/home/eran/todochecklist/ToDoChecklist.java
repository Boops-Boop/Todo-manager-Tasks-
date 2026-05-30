package home.eran.todochecklist;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "todo_checklist")
@Data
public class ToDoChecklist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "text", nullable = false, columnDefinition = "TEXT")
    private String text;

    @Column(name = "created_date", nullable = false)
    private LocalDate createdDate;

    @Column(name = "target_date")
    private LocalDate targetDate;

    @Column(name = "done_date")
    private LocalDate doneDate;

    @Min(value = 1, message = "Priority must be at least 1")
    @Max(value = 5, message = "Priority must not exceed 5")
    @Column(name = "priority", nullable = false)
    private Short priority = 1;

    @PrePersist
    protected void onCreate() {
        if (createdDate == null) {
            createdDate = LocalDate.now();
        }
    }

    // Constructors
    public ToDoChecklist() {
    }

    public ToDoChecklist(String text, LocalDate targetDate, Short priority) {
        this.text = text;
        this.targetDate = targetDate;
        this.priority = priority;
        this.createdDate = LocalDate.now();
    }
}
