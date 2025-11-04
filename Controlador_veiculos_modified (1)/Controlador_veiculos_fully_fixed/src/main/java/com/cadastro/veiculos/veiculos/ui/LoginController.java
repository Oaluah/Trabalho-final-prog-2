package com.cadastro.veiculos.veiculos.ui;

import com.cadastro.veiculos.veiculos.model.Operator;
import com.cadastro.veiculos.veiculos.service.AuthService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;

public class LoginController {

    @FXML private TextField loginField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;
    @FXML private Label statusLabel;

    private final AuthService auth = new AuthService();

    @FXML
    public void initialize() {
        statusLabel.setText("");
    }

    @FXML
    private void onLogin(ActionEvent ev) {
        String login = loginField.getText().trim();
        String pwd = passwordField.getText();
        Operator op = auth.authenticate(login, pwd);
        if (op == null) {
            statusLabel.setText("Credenciais inválidas");
            return;
        }
        // open main window
        try {
            FXMLLoader loader = new FXMLLoader();
            InputStream is = getClass().getResourceAsStream("/fxml/main.fxml");
            loader.setLocation(getClass().getResource("/fxml/main.fxml"));
            Scene scene = new Scene(loader.load(is));
            // pass current operator to main controller to adjust UI
            com.cadastro.veiculos.veiculos.ui.MainController mainCtrl = loader.getController();
            if (mainCtrl != null) mainCtrl.setCurrentOperator(op);
            Stage stage = (Stage) loginButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setResizable(true);
            stage.setTitle("Controle de Veículos - Operador: " + op.getNome());
        } catch (IOException e) {
            statusLabel.setText("Erro ao abrir aplicação: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
