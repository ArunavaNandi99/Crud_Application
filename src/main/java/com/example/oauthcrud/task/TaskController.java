//package com.example.oauthcrud.task;
//
//import jakarta.validation.Valid;
//import java.util.List;
//import org.springframework.http.HttpStatus;
//import org.springframework.security.oauth2.core.oidc.user.OidcUser;
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.server.ResponseStatusException;
//
//@RestController
//@RequestMapping("/api/tasks")
//public class TaskController {
//    private final TaskRepository repository;
//
//    public TaskController(TaskRepository repository) {
//        this.repository = repository;
//    }
//
//    @GetMapping
//    public List<Task> list(@AuthenticationPrincipal OidcUser user) {
//        return repository.findAllByOwnerSubjectOrderByCreatedAtDesc(user.getSubject());
//    }
//
//    @PostMapping
//    @ResponseStatus(HttpStatus.CREATED)
//    public Task create(@Valid @RequestBody TaskRequest request,
//                       @AuthenticationPrincipal OidcUser user) {
//        Task task = new Task(request.title(), request.description(), user.getSubject());
//        task.setCompleted(request.completed());
//        return repository.save(task);
//    }
//
//    @PutMapping("/{id}")
//    public Task update(@PathVariable Long id, @Valid @RequestBody TaskRequest request,
//                       @AuthenticationPrincipal OidcUser user) {
//        Task task = ownedTask(id, user.getSubject());
//        task.setTitle(request.title());
//        task.setDescription(request.description());
//        task.setCompleted(request.completed());
//        return repository.save(task);
//    }
//
//    @DeleteMapping("/{id}")
//    @ResponseStatus(HttpStatus.NO_CONTENT)
//    public void delete(@PathVariable Long id, @AuthenticationPrincipal OidcUser user) {
//        repository.delete(ownedTask(id, user.getSubject()));
//    }
//
//    private Task ownedTask(Long id, String subject) {
//        return repository.findByIdAndOwnerSubject(id, subject)
//            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
//    }
//}
