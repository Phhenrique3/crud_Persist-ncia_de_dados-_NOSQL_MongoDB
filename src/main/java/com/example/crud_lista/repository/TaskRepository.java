package com.example.crud_lista.repository;

import com.example.crud_lista.model.Task;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TaskRepository extends MongoRepository <Task, String> {
}
