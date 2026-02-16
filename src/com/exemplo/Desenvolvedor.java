package com.exemplo;

public class Desenvolvedor extends Funcionario {
    private double valorHora;
    private int horasTrabalhadas;

    public Desenvolvedor(String nome, String cpf, double valorHora, int horasTrabalhadas) {
        super(nome, cpf);
        this.valorHora = valorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    @Override
    public double calcularSalario() {
        return valorHora * horasTrabalhadas;
    }
}