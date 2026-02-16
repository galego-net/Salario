package com.exemplo;

import java.util.ArrayList;
import java.util.List;

public class SistemaPrincipal {
    public static void main(String[] args) {

        // Criamos uma lista genérica de Funcionários
        List<Funcionario> folhaPagamento = new ArrayList<>();

        // Adicionamos objetos específicos (Gerente, Desenvolvedor)
        // Isso funciona porque ambos SÃO Funcionários.
        folhaPagamento.add(new Gerente("Maria Chefe", "123.456.789-00", 5000, 2000));
        folhaPagamento.add(new Desenvolvedor("João Java", "111.222.333-44", 100, 160));
        folhaPagamento.add(new Desenvolvedor("Pedro Python", "555.666.777-88", 120, 150));

        System.out.println("=== FOLHA DE PAGAMENTO ===");

        // Iteramos sobre a lista.
        // A variável 'f' é genérica, mas o Java sabe qual método chamar em tempo de execução.
        for (Funcionario f : folhaPagamento) {
            System.out.println(f.getDados());
            System.out.printf("Salário: R$ %.2f%n", f.calcularSalario());
            System.out.println("-------------------------");
        }
    }
}