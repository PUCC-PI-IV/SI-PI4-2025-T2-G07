package com.example.biotrackBack.entity;

public class BuscarPacienteDTO {
    private String nome;
    private Integer medicoID;

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getMedicoID() {
        return medicoID;
    }
    public void setMedicoID(Integer medicoID) {
        this.medicoID = medicoID;
    }
}
