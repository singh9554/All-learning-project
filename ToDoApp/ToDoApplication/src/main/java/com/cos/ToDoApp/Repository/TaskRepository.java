package com.cos.ToDoApp.Repository;

import com.cos.ToDoApp.model.ToDoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<ToDoModel,Long>{
}
