package com.exemplo;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SistemaRhGui extends Application {

    // Lista que conecta os dados à tabela (Observer Pattern)
    private ObservableList<Funcionario> listaFuncionarios = FXCollections.observableArrayList();

    // Campos de texto (precisamos deles fora do start para limpar depois)
    private TextField txtNome = new TextField();
    private TextField txtCpf = new TextField();
    private TextField txtValor1 = new TextField(); // Salário Base ou Valor Hora
    private TextField txtValor2 = new TextField(); // Bônus ou Horas Trab.
    private ComboBox<String> cbTipo = new ComboBox<>();

    @Override
    public void start(Stage stage) {

        // --- 1. CONFIGURAR A TABELA ---
        TableView<Funcionario> tabela = new TableView<>();

        // Coluna Nome
        TableColumn<Funcionario, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome")); // Busca getNome()

        // Coluna Tipo (Gerente ou Dev)
        TableColumn<Funcionario, String> colTipo = new TableColumn<>("Cargo");
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo")); // Busca getTipo()

        // Coluna Salário (Aqui está a mágica do Polimorfismo visual!)
        TableColumn<Funcionario, Double> colSalario = new TableColumn<>("Salário Final");
        colSalario.setCellValueFactory(new PropertyValueFactory<>("salarioFinal")); // Busca getSalarioFinal()

        tabela.getColumns().addAll(colNome, colTipo, colSalario);
        tabela.setItems(listaFuncionarios); // Liga a lista à tabela

        // --- 2. FORMULÁRIO DE CADASTRO ---
        cbTipo.getItems().addAll("Gerente", "Desenvolvedor");
        cbTipo.setValue("Gerente"); // Valor padrão
        cbTipo.setPromptText("Selecione o Cargo");

        // Labels dinâmicos (mudam o texto dependendo do cargo)
        Label lblVal1 = new Label("Salário Base:");
        Label lblVal2 = new Label("Bônus:");

        // Ação ao mudar o combobox (só visual)
        cbTipo.setOnAction(e -> {
            if (cbTipo.getValue().equals("Gerente")) {
                lblVal1.setText("Salário Base:");
                lblVal2.setText("Bônus:");
            } else {
                lblVal1.setText("Valor por Hora:");
                lblVal2.setText("Horas Trabalhadas:");
            }
        });

        Button btnAdicionar = new Button("Adicionar Funcionário");
        btnAdicionar.setOnAction(e -> adicionarFuncionario());

        // --- 3. LAYOUT ---
        VBox layout = new VBox(10); // Espaçamento vertical
        layout.setPadding(new Insets(15));

        // Organizando os campos
        layout.getChildren().addAll(
                new Label("Nome:"), txtNome,
                new Label("CPF:"), txtCpf,
                new Label("Cargo:"), cbTipo,
                lblVal1, txtValor1,
                lblVal2, txtValor2,
                btnAdicionar,
                new Separator(),
                new Label("Lista de Pagamentos:"),
                tabela
        );

        Scene scene = new Scene(layout, 400, 600);
        stage.setTitle("Sistema RH - POO + JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    // Lógica separada para ficar organizado
    private void adicionarFuncionario() {
        try {
            String nome = txtNome.getText();
            String cpf = txtCpf.getText();
            double v1 = Double.parseDouble(txtValor1.getText());
            double v2 = Double.parseDouble(txtValor2.getText());
            String tipo = cbTipo.getValue();

            Funcionario novoFunc;

            // --- AQUI ACONTECE A LIGAÇÃO COM O SEU CÓDIGO POO ---
            if (tipo.equals("Gerente")) {
                // Instancia um Gerente (Polimorfismo: Guarda na variável Funcionario)
                novoFunc = new Gerente(nome, cpf, v1, v2);
            } else {
                // Instancia um Desenvolvedor
                // v1 = valorHora, v2 (convertido para int) = horas
                novoFunc = new Desenvolvedor(nome, cpf, v1, (int)v2);
            }

            // Adiciona na lista. A Tabela atualiza sozinha.
            listaFuncionarios.add(novoFunc);

            // Limpar campos
            txtNome.clear();
            txtCpf.clear();
            txtValor1.clear();
            txtValor2.clear();

        } catch (NumberFormatException e) {
            System.out.println("Erro: Digite números válidos!");
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
