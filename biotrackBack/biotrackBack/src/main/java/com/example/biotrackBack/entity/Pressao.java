package com.example.biotrackBack.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Pressao")
public class Pressao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pressaoID")
    private Integer pressaoID;

    @ManyToOne
    @JoinColumn(name = "pacienteID", nullable = false)
    private Paciente paciente;

    @Column(nullable = false)
    private LocalDateTime dataHora;

    @Column(nullable = false)
    private Integer sistolica;

    @Column(nullable = false)
    private Integer diastolica;

    public Pressao() {
    }

    public Integer getPressaoID() {
        return pressaoID;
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

    public Integer getSistolica() {
        return sistolica;
    }

    public void setSistolica(Integer sistolica) {
        this.sistolica = sistolica;
    }

    public Integer getDiastolica() {
        return diastolica;
    }

    public void setDiastolica(Integer diastolica) {
        this.diastolica = diastolica;
    }

    @Override
    public String toString() {
        return "Pressao{" +
                "pressaoID=" + pressaoID +
                ", paciente=" + (paciente != null ? paciente.getPacienteID() : null) +
                ", dataHora=" + dataHora +
                ", sistolica=" + sistolica +
                ", diastolica=" + diastolica +
                '}';
    }
}
