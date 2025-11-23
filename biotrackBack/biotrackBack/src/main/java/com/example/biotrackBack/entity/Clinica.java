package com.example.biotrackBack.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "clinica")
public class Clinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "clinicaID")
    private Integer clinicaID;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String token;

    // Construtor padrão
    public Clinica() {
    }

    // Construtor com parâmetros
    public Clinica(Integer clinicaID, String nome, String token) {
        this.clinicaID = clinicaID;
        this.nome = nome;
        this.token = token;
    }

    // Getters e Setters
    public Integer getClinicaID() {
        return clinicaID;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    @Override
    public String toString() {
        return "Clinica{" +
                "clinicaID=" + clinicaID +
                ", nome='" + nome + '\'' +
                ", token='" + token + '\'' +
                '}';
    }
}
