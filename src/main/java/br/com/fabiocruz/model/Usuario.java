package br.com.fabiocruz.model;

public class Usuario {
    // 1. Atributos privados (Encapsulamento)
    private int id;
    private String nome;
    private String email;

    // 2. Construtor (Para criar o objeto com dados)
    public Usuario(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    // 3. Getters e Setters (Para acessar e modificar os dados)
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    // Faça o mesmo para ID e Email (ou use o atalho do Eclipse: Alt + Shift + S)
}