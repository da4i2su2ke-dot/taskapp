package com.example.taskapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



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

    
}