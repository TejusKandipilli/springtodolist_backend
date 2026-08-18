package org.example.springtodolist.controller;

import org.example.springtodolist.model.Task;
import org.example.springtodolist.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "https://spring-todo-jet.vercel.app/")
public class TaskController {
    @Autowired
    private TaskRepository taskRepository;

    public TaskRepository getTaskRepository() {
        return taskRepository;
    }


    public void setTaskRepository(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @PostMapping("/task")
    public Task addTask(@RequestBody Task task) {
        task.setCreatedon(new Date());
        task.setFinished(false);
        return taskRepository.save(task);
    }

    @GetMapping("/tasks")
    public List<Task> getTasks() {
        return taskRepository.findAll();
    }

    @GetMapping("/task/{taskid}")
    public Task getTaskById(@PathVariable int taskid) {
        Optional<Task> task = taskRepository.findById(taskid);
        return task.orElse(null);
    }

    @GetMapping("/tasks/date/{deadline}")
    public List<Task> getTasksDeadlineBefore(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date deadline) {
        return taskRepository.getTasksBeforeDeadline(deadline);
    }

    @GetMapping("/tasks/keyword/{keyword}")
    public List<Task> getTasksByKeyword(@PathVariable String keyword) {
        return taskRepository.getTasksByKeyword(keyword);
    }

    @PutMapping("/task")
    public Task updateTask(@RequestBody Task task) {
        return taskRepository.save(task);
    }

    @DeleteMapping("/task/{id}")
    public void deleteTask(@PathVariable int id) {
        taskRepository.deleteById(id);
    }
}
