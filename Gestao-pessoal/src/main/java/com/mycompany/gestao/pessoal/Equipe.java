/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestao.pessoal;

/**
 *
 * @author aluno
 */
import java.util.List;

public class Equipe {
    private int id;
    private String nome;
    private String tipo;
    private String status;
    private List<Bombeiro> bombeiros;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Bombeiro> getBombeiros() {
        return bombeiros;
    }

    public void setBombeiros(List<Bombeiro> bombeiros) {
        this.bombeiros = bombeiros;
    }
}
