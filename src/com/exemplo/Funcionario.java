package com.exemplo;

public abstract class Funcionario {

    protected String nome;
    protected String cpf;

    public Funcionario(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    // --- MÉTODO ABSTRATO ---
    public abstract double calcularSalario();

    // --- MÉTODOS PARA O JAVAFX (Table View) ---
    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    // Usado pela coluna "Salário Final" da tabela
    public double getSalarioFinal() {
        return this.calcularSalario();
    }

    // Usado pela coluna "Cargo" da tabela
    public String getTipo() {
        return this.getClass().getSimpleName();
    }

    // --- MÉTODO PARA O CONSOLE (Correção do seu erro) ---
    // Adicione este método de volta para o SistemaPrincipal funcionar
    public String getDados() {
        return "Nome: " + nome + " | CPF: " + cpf;
    }
}