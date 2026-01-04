package com.cos.ToDoApp.Services;
import java.time.LocalDateTime;
import java.util.List;

import com.cos.ToDoApp.Repository.TaskRepository;
import com.cos.ToDoApp.model.ToDoModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TaskServices {

    @Autowired
    TaskRepository repository;

    //Get Task
    public List<ToDoModel> TaskList(){
        return repository.findAll();
    }

    //Post Task
    public ToDoModel CreateTask(ToDoModel task){
         ToDoModel mod = new ToDoModel();
         mod.setTask(task.getTask());
         mod.setCreatedAt(LocalDateTime.now());
         mod.setCompleted(false);
        return repository.save(mod);
    }
    //Delete Task
    public ToDoModel deleteTask(long id){
        ToDoModel task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: "+ id));
        repository.delete(task);
        return task;
    }
}
