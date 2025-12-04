package com.example.biotrackBack.entity;

import jakarta.persistence.*;

@Entity
public class ContatoEmergencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer contatoID;

    private String nome;
    private String email;
    private String telefone;
    private String parentesco;

    @ManyToOne
    @JoinColumn(name = "pacienteID")
    private Paciente paciente;

    public ContatoEmergencia() {}

    public Integer getContatoID() { return contatoID; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getParentesco() { return parentesco; }
    public void setParentesco(String parentesco) { this.parentesco = parentesco; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
}