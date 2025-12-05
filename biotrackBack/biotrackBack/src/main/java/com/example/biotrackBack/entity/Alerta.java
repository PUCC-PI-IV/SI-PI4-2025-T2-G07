package com.example.biotrackBack.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Alerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String tipo;
    private String mensagem;

    private LocalDateTime data;

    @ManyToOne
    @JoinColumn(name = "pacienteID")
    private Paciente paciente;

    public Alerta() {}

    public Integer getId() { return id; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }

    public LocalDateTime getData() { return data; }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
}