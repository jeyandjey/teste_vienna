package br.com.etecia.epictask.controller;

import java.time.LocalDateTime;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import br.com.etecia.epictask.model.Task;
import br.com.etecia.epictask.repository.TaskRepository;

@Controller
@RequestMapping("/feed")
public class TaskController {

    private final TaskRepository repository;

    public TaskController(TaskRepository repository) {
        this.repository = repository;
    }

    // Feed - lista posts
    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("posts", repository.findAll());
        return "feed"; // arquivo tfeed.html
    }

    // Form para criar post
    @GetMapping("/form")
    public String showForm(Task task) {
        return "form"; // arquivo form.html
    }

    // Salvar post (usando o mesmo arquivo form.html)
    @PostMapping("/form")
    public String create(Task task) {
        if (task.getCreatedAt() == null) {
            task.setCreatedAt(LocalDateTime.now());
        }
        repository.save(task);
        return "redirect:/feed";
    }

    // Endpoint para curtir (exemplo simples via GET, você pode trocar para POST/AJAX)
    @PostMapping("/{id}/like")
    public String like(@PathVariable Long id) {
        repository.findById(id).ifPresent(t -> {
            t.setLikes(t.getLikes() + 1);
            repository.save(t);
        });
        return "redirect:/feed";
    }
}
