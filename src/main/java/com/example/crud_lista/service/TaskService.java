package com.example.crud_lista.service;


import com.example.crud_lista.exception.ResourceNotFoundException;
import com.example.crud_lista.model.Status;
import com.example.crud_lista.model.Task;
import com.example.crud_lista.repository.TaskRepository;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task criar(Task task) {
        task.setDataCriacao(Instant.now());
        if (task.getStatus() == null) {
            task.setStatus(Status.PENDENTE);
        }
        return taskRepository.save(task);
    }

    public List<Task> listarTodos() {
        return taskRepository.findAll();
    }

    public Task buscarPorId(String id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada com id: " + id));
    }

    public Task atualizar(String id, Task atualizado) {
        Task existente = buscarPorId(id);
        // atualizar campos permitidos
        existente.setTitulo(atualizado.getTitulo());
        existente.setDescricao(atualizado.getDescricao());
        existente.setDataConclusao(atualizado.getDataConclusao());
        existente.setStatus(atualizado.getStatus());
        return taskRepository.save(existente);
    }

    public void deletar(String id) {
        Task existente = buscarPorId(id);
        taskRepository.delete(existente);
    }

}
