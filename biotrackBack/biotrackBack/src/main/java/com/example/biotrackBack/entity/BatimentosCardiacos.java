package com.example.biotrackBack.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "BatimentosCardiacos")
public class BatimentosCardiacos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "batimentosID")
    private Integer batimentosID;

    @ManyToOne
    @JoinColumn(name = "pacienteID", nullable = false)
    private Paciente paciente;

    @Column(nullable = false)
    private LocalDateTime dataHora;

    @Column(nullable = false)
    private Integer valor;

    public BatimentosCardiacos() {
    }

    public Integer getBatimentosID() {
        return batimentosID;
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

    public Integer getValor() {
        return valor;
    }

    public void setValor(Integer valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "BatimentosCardiacos{" +
                "batimentosID=" + batimentosID +
                ", paciente=" + (paciente != null ? paciente.getPacienteID() : null) +
                ", dataHora=" + dataHora +
                ", valor=" + valor +
                '}';
    }
}
