package com.example.crud_lista.dto;

import com.example.crud_lista.model.Status;

import java.time.Instant;

public class TaskDTO {

    private String id;

    private String titulo;

    private String descricao;

    private Instant dataCriacao;

    private Instant dataConclusao;

    private Status status;

    public TaskDTO() {}

    // getters e setters...
    public String getId() {return id;}
    public void setId(String id) {this.id = id;}
    public String getTitulo() {return titulo;}
    public void setTitulo(String titulo) {this.titulo = titulo;}
    public String getDescricao() {return descricao;}
    public void setDescricao(String descricao) {this.descricao = descricao;}
    public Instant getDataCriacao() {return dataCriacao;}
    public void setDataCriacao(Instant dataCriacao) {this.dataCriacao = dataCriacao;}
    public Instant getDataConclusao() {return dataConclusao;}
    public void setDataConclusao(Instant dataConclusao) {this.dataConclusao = dataConclusao;}
    public Status getStatus() {return status;}
    public void setStatus(Status status) {this.status = status;}
}
