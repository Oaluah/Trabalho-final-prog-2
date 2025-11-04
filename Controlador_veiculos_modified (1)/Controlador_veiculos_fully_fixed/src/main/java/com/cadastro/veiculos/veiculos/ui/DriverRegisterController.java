package com.cadastro.veiculos.veiculos.ui;

import com.cadastro.veiculos.veiculos.model.Driver;
import com.cadastro.veiculos.veiculos.service.DriverService;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class DriverRegisterController {

    @FXML private TextField nomeField;
    @FXML private TextField enderecoField;
    @FXML private TextField cnhField;
    @FXML private TextField setorField;
    @FXML private Label statusLabel;

    private final DriverService service = new DriverService();

    @FXML
    public void initialize() {
        statusLabel.setText("");
    }

    @FXML
    public void saveDriver() {
        try {
            Driver d = new Driver();
            d.setNome(nomeField.getText());
            d.setEndereco(enderecoField.getText());
            d.setCnh(cnhField.getText());
            d.setSetor(setorField.getText());
            String cnh = cnhField.getText() != null ? cnhField.getText().trim() : "";
            if (cnh.isEmpty()) {
                AlertUtils.showError(nomeField.getScene().getWindow(), "Erro ao salvar motorista", null, "Informe a CNH do motorista.");
                statusLabel.setText("CNH vazia");
                return;
            }
            if (service.existsByCnh(cnh)) {
                AlertUtils.showError(nomeField.getScene().getWindow(), "Motorista já cadastrado", null,
                        "Já existe um motorista cadastrado com a CNH: " + cnh);
                statusLabel.setText("Motorista duplicado");
                return;
            }
            service.save(d);
            AlertUtils.showInfo(nomeField.getScene().getWindow(), "Motorista salvo", null, "Motorista salvo com sucesso.");
            statusLabel.setText("Motorista salvo com sucesso.");
            nomeField.clear(); enderecoField.clear(); cnhField.clear(); setorField.clear();
        } catch (Exception e) {
            statusLabel.setText("Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
