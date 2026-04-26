package com.example.taskapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@Controller
public class TaskController{

    @Autowired
    public TaskService taskService;
    
    @GetMapping("/tasks")
    public String getAllTask(Model model) {
        model.addAttribute("tasks", taskService.getAllTask());
        return "tasks";
    }
    @PostMapping("/tasks/add")
    public String addTask(Task task){
        taskService.addTask(task);
        return "redirect:/tasks";
    }

    @PostMapping("/tasks/update/{id}")
    public String updateTask(@PathVariable Long id, @RequestParam String title) {
        taskService.updateTask(id, title);
        return "redirect:/tasks";
    }

    @PostMapping("/tasks/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }

    @PostMapping("/tasks/toggle/{id}")
    public String toggleCompleted(@PathVariable Long id) {
        taskService.toggleCompleted(id); 
        return "redirect:/tasks";
    }
    
    
}