package com.vihan.selfproject.controller;

import com.vihan.selfproject.entity.SubTask;
import com.vihan.selfproject.entity.Task;
import com.vihan.selfproject.repository.SubTaskRepository;
import com.vihan.selfproject.repository.TaskRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class TaskController {
    final private TaskRepository taskRepository;
    final private SubTaskRepository subTaskRepository;

    public TaskController(TaskRepository taskRepository, SubTaskRepository subTaskRepository) {
        this.taskRepository = taskRepository;
        this.subTaskRepository = subTaskRepository;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        return "index";
    }

    @GetMapping("/tasks/new")
    public String taskForm(Model model) {
        model.addAttribute("task", new Task());
        return "taskForm";
    }
    @GetMapping("/tasks/{id}")
    public String viewTask(@PathVariable long id , Model model) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid task id " + id));
      model.addAttribute("task", task);
      model.addAttribute("newSubTask", new SubTask());
      return "taskShow";
    }

@PostMapping("/tasks/save")
    public String saveTask(@Valid @ModelAttribute("task") Task task , BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) {
            return "taskForm";
        }
       taskRepository.save(task);
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/subtasks")
    public String saveSubTask(@PathVariable long id,@ModelAttribute("newSubTask") SubTask subTask) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid task id " + id));

        subTask.setTask(task);
        subTask.setIsComplete(false);
        subTaskRepository.save(subTask);
        return "redirect:/tasks/" + id;
    }
@PostMapping("/subtasks/{subId}/toggle")
    public String toggleSubTask(@PathVariable long subId) {
        SubTask subTask = subTaskRepository.findById(subId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid subtask id " + subId));
    subTask.setIsComplete(!subTask.isComplete());
    subTaskRepository.save(subTask);

    Long taskId = subTask.getTask().getId();
    return "redirect:/tasks/" + taskId;
    }

    @PostMapping("subtasks/{subId}/delete")
    public String deleteSubTask(@PathVariable long subId)
    {
        SubTask subTask = subTaskRepository.findById(subId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid subtask id " + subId));

        Long taskId = subTask.getTask().getId();
        subTaskRepository.deleteById(subId);
        return "redirect:/tasks/" + taskId;
    }
     @GetMapping("/tasks/{id}/edit")
    public String editTask(@PathVariable long id, Model model) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid task id " + id));
        model.addAttribute("task", task);
        return "taskForm";
    }

    @PostMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable long id) {
     taskRepository.deleteById(id);
    return "redirect:/";
    }
}
