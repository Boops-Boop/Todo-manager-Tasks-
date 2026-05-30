package home.eran.todochecklist;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
@RequestMapping("/ui/todo")
public class ToDoViewController {

    private final ToDoService service;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("todos", service.getAll());
        model.addAttribute("newTodo", new ToDoRequest());
        return "todo/index";
    }

    @PostMapping
    public String create(@ModelAttribute("newTodo") ToDoRequest request) {
        service.save(request);
        return "redirect:/ui/todo";
    }

    @GetMapping("/complete/{id}")
    public String complete(@PathVariable Long id) {
        service.completeTask(id);
        return "redirect:/ui/todo";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteTodo(id);
        return "redirect:/ui/todo";
    }

    @GetMapping("/date")
    public String byDate(@RequestParam LocalDate targetDate, Model model) {
        model.addAttribute("todos", service.getAllByTargetDate(targetDate));
        model.addAttribute("newTodo", new ToDoRequest());
        return "todo/index";
    }
}
