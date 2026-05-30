package home.eran.todochecklist;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RequestMapping("/todo")
@RestController
@RequiredArgsConstructor
public class ToDoController {

    private final ToDoService service;

    @PostMapping
    public ToDoChecklist createTodo(
            @Valid @RequestBody ToDoRequest todo) {
        return service.save(todo);
    }

    @GetMapping
    public ResponseEntity<List<ToDoChecklist>> getAllList() {
        List<ToDoChecklist> list = service.getAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/date/{targetDate}")
    public ResponseEntity<List<ToDoChecklist>> getAllByTargetDateList(@PathVariable LocalDate targetDate) {
        List<ToDoChecklist> list = service.getAllByTargetDate(targetDate);
        return ResponseEntity.ok(list);
    }

    @PutMapping("/complete/{id}")
    public ResponseEntity<?> completeTask(@PathVariable Long id){
        service.completeTask(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/completed")
    public List<ToDoChecklist> getAllByCompletion() {
        return service.getAllCompleted();
    }

    @GetMapping("/notCompleted")
    public List<ToDoChecklist> getAllNotByCompletion() {
        return service.getAllNotCompleted();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteTodo(
            @PathVariable Long id) {

        service.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }
}
