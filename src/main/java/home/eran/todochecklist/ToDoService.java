package home.eran.todochecklist;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ToDoService {
    private final ToDoRepository repository;

    public ToDoChecklist save(@Valid ToDoRequest todo) {
        ToDoChecklist list = new ToDoChecklist(todo.getText(), todo.getTargetDate(), todo.getPriority());
        repository.save(list);
        return list;
    }

    public List<ToDoChecklist> getAll() {
        List<ToDoChecklist> list = repository.findAllByOrderByTargetDateAscPriorityDesc();

         return list;
    }

    public List<ToDoChecklist> getAllByTargetDate(LocalDate dateServ) {
        List<ToDoChecklist> list = repository.findAllByTargetDateOrderByPriorityDesc(dateServ);
        return list;
    }

    public void completeTask(Long id) {
        Optional<ToDoChecklist> completed = repository.findById(id);
        completed.ifPresent(toDo -> {
            toDo.setDoneDate(LocalDate.now());
            repository.save(toDo);
        });
    }

    public List<ToDoChecklist> getAllCompleted() {
        return repository.findAllByDoneDateIsNotNull();
    }

    public List<ToDoChecklist> getAllNotCompleted() {
        return repository.findAllByDoneDateIsNull();
    }

    public void deleteTodo(Long id) {

        if (!repository.existsById(id)) {
            throw new RuntimeException("Todo not found");
        }

        repository.deleteById(id);
    }
}
