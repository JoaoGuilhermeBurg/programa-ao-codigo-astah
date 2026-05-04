/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestao.pessoal;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aluno
 */
public class Ocorrencia {
    private int id;
    private String tipo;
    private String data;
    private String hora;
    private String status;
    private List<Equipe> equipes = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void iniciar() {
        this.status = "em andamento";
    }

    public void atualizarStatus(String status) {
        this.status = status;
    }

    public void finalizar() {
        this.status = "finalizada";
    }

    public void adicionarEquipe(Equipe equipe) {
        equipes.add(equipe);
    }
}
