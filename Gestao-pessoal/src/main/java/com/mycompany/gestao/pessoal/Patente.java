/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestao.pessoal;

/**
 *
 * @author aluno
 */
public class Patente {
    private int identificadorPatente;
    private String nome;
    private int nivelHierarquico;
    private String descricao;

    public int getIdentificadorPatente() {
        return identificadorPatente;
    }

    public void setIdentificadorPatente(int identificadorPatente) {
        this.identificadorPatente = identificadorPatente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNivelHierarquico() {
        return nivelHierarquico;
    }

    public void setNivelHierarquico(int nivelHierarquico) {
        this.nivelHierarquico = nivelHierarquico;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}