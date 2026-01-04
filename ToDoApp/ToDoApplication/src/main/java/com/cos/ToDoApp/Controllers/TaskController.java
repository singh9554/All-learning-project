package com.cos.ToDoApp.Controllers;
import java.util.List;
import com.cos.ToDoApp.Services.TaskServices;
import com.cos.ToDoApp.model.ToDoModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TaskController {

    @Autowired
    TaskServices services;
    @GetMapping("/tasks")
    public List<ToDoModel> getTask(){

        return services.TaskList();
    }

    @PostMapping("/add")
    public ToDoModel create(@RequestBody ToDoModel task){

        return services.CreateTask(task);
    }

    @DeleteMapping("/{id}")
    public ToDoModel delete(@PathVariable long id){

        return services.deleteTask(id);
    }
}
