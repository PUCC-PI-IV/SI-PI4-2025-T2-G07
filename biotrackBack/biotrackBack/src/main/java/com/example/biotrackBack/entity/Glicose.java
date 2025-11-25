package com.example.biotrackBack.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Glicose")
public class Glicose {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "glicoseID")
    private Integer glicoseID;

    @ManyToOne
    @JoinColumn(name = "pacienteID", nullable = false)
    private Paciente paciente;

    @Column(nullable = false)
    private LocalDateTime dataHora;

    @Column(nullable = false)
    private Double valor;

    public Glicose() {
    }

    public Integer getGlicoseID() {
        return glicoseID;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Glicose{" +
                "glicoseID=" + glicoseID +
                ", paciente=" + (paciente != null ? paciente.getPacienteID() : null) +
                ", dataHora=" + dataHora +
                ", valor=" + valor +
                '}';
    }
}
