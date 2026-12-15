package ru.practice.tasks;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskRepository repository;

    public TaskController(TaskRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Task> findAll() {
        return repository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task create(@RequestBody CreateTask request) {
        if (request.title() == null || request.title().isBlank() || request.title().length() > 255) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Title must contain 1-255 characters");
        }
        return repository.create(request.title().trim());
    }

    public record CreateTask(String title) {}
}
