package com.example.crud_lista.controller;

import com.example.crud_lista.model.Task;
import com.example.crud_lista.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
@Validated
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Task>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> buscarPorId(@PathVariable String id) {
        Task task = service.buscarPorId(id);
        return ResponseEntity.ok(task);
    }

    @PostMapping
    public ResponseEntity<Task> criar(@RequestBody Task task) {
        Task criado = service.criar(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> atualizar(@PathVariable String id, @RequestBody Task atualizado) {
        Task modificado = service.atualizar(id, atualizado);
        return ResponseEntity.ok(modificado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable String id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
