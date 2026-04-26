package com.example.taskapp;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class TaskService {
    @Autowired
    public TaskRepository taskRepository;
    public List<Task> getAllTask(){
        return taskRepository.findAll();
    }

    public void addTask(Task task){
        taskRepository.save(task);
    }

    public void deleteTask(Long id){
        taskRepository.deleteById(id);
    }

    public void updateTask(Long id, String title){
        Task task = taskRepository.findById(id).orElseThrow();
        task.setTitle(title);
        taskRepository.save(task);
    }

    public void toggleCompleted(Long id){
       Task task =  taskRepository.findById(id).orElseThrow();
       task.setCompleted(!task.isCompleted());
       taskRepository.save(task);
    }
}
