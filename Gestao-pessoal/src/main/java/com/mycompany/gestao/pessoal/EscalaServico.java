/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestao.pessoal;

/**
 *
 * @author aluno
 */
public class EscalaServico {
    private int id;
    private String data;
    private String turno;
    private String bombeiro;
    
    public void alocarBombeiro(String bombeiro) {
        this.bombeiro = bombeiro;
    }

    public boolean verificarConflito(String novaData, String novoTurno) {
        return this.data.equals(novaData) && this.turno.equals(novoTurno);
    }

    public void cancelarEscala() {
        this.bombeiro = null;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public String getBombeiro() {
        return bombeiro;
    }

    public void setBombeiro(String bombeiro) {
        this.bombeiro = bombeiro;
    }
}
