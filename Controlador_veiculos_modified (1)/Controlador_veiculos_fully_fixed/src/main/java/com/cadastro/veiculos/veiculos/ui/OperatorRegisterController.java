package com.cadastro.veiculos.veiculos.ui;

import com.cadastro.veiculos.veiculos.model.Operator;
import com.cadastro.veiculos.veiculos.service.OperatorService;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class OperatorRegisterController {

    @FXML private TextField codigoField;
    @FXML private TextField nomeField;
    @FXML private TextField loginField;
    @FXML private PasswordField passwordField;
    @FXML private Label statusLabel;

    private final OperatorService service = new OperatorService();

    @FXML
    public void initialize() {
        statusLabel.setText("");
    }

    @FXML
    public void saveOperator() {
        try {
            Operator o = new Operator();
            o.setCodigo(codigoField.getText());
            o.setNome(nomeField.getText());
            o.setLogin(loginField.getText());
            String pwd = passwordField.getText();
            service.save(o, pwd);
            statusLabel.setText("Operador salvo com sucesso.");
            codigoField.clear(); nomeField.clear(); loginField.clear(); passwordField.clear();
        } catch (Exception e) {
            statusLabel.setText("Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
