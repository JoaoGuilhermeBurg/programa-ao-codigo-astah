/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestao.pessoal;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aluno
 */
public class Bombeiro {
    private int identificadorBombeiro;
    private String nome;
    private String cpf;
    private String matricula;
    private String dataNascimento;
    private String patente;
    private String especialidade;
    private String contato;
    private String status;
    private List<Equipe> equipes = new ArrayList<>();
    private List<Treinamento> treinamentos = new ArrayList<>();


    public int getIdentificadorBombeiro() {
        return identificadorBombeiro;
    }

    public void setIdentificadorBombeiro(int identificadorBombeiro) {
        this.identificadorBombeiro = identificadorBombeiro;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public void cadastrar() {
        System.out.println("Bombeiro cadastrado: " + nome);
    }

    public void atualizarDados(String nome, String contato) {
        this.nome = nome;
        this.contato = contato;
    }

    public void alterarStatus(String novoStatus) {
        this.status = novoStatus;
    }

    public void adicionarEquipe(Equipe equipe) {
        equipes.add(equipe);
    }

    public void removerEquipe(Equipe equipe) {
        equipes.remove(equipe);
    }

    public void adicionarTreinamento(Treinamento t) {
        treinamentos.add(t);
    }

    public boolean verificarDisponibilidade() {
        return "ativo".equalsIgnoreCase(status);
    }
}
