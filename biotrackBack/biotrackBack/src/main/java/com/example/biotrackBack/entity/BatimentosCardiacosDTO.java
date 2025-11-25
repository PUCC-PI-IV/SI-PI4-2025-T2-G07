package com.example.biotrackBack.entity;

import java.time.LocalDateTime;

public class BatimentosCardiacosDTO {

    private Integer pacienteID;
    private LocalDateTime dataHora;
    private Integer valor;

    public Integer getPacienteID() {
        return pacienteID;
    }

    public void setPacienteID(Integer pacienteID) {
        this.pacienteID = pacienteID;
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
}
