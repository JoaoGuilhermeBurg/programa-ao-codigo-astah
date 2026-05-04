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
public class Usuario {
    private int id;
    private String login;
    private String senha;
    private String perfil;
    
     private List<Bombeiro> bombeiros = new ArrayList<>();

    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }

    public void cadastrarBombeiro(Bombeiro b) {
        bombeiros.add(b);
    }

    public void atualizarBombeiro(Bombeiro b, String novoNome) {
        b.setNome(novoNome);
    }

    public void excluirBombeiro(Bombeiro b) {
        bombeiros.remove(b);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getPerfil() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }
}
