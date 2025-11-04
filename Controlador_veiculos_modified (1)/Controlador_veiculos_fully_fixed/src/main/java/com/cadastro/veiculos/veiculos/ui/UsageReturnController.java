package com.cadastro.veiculos.veiculos.ui;

import com.cadastro.veiculos.veiculos.service.UsageService;
import com.cadastro.veiculos.veiculos.service.VehicleService;
import com.cadastro.veiculos.veiculos.model.Vehicle;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Optional;

public class UsageReturnController {

    @FXML private TextField placaField;
    @FXML private Label statusLabel;

    private final UsageService usageService = new UsageService();
    private final VehicleService vehicleService = new VehicleService();

    @FXML
    public void onRegistrarDevolucao() {
        try {
            String placa = placaField.getText();
            if (placa == null || placa.isBlank()) {
                statusLabel.setText("Informe a placa.");
                return;
            }
            Optional<Vehicle> vOpt = vehicleService.findByPlaca(placa);
            if (!vOpt.isPresent()) {
                statusLabel.setText("Veículo não encontrado.");
                return;
            }
            // se o MainController mantiver o operador logado, ideal passar operatorId aqui.
            // por enquanto, registramos sem operatorId (ou use um método que busque operator logado)
            boolean ok = usageService.registerReturnByVehicleId(vOpt.get().getId());
            if (ok) {
                AlertUtils.showInfo(placaField.getScene().getWindow(), "Devolução registrada", null,
                        "Devolução registrada com sucesso.");
                statusLabel.setText("Devolução registrada com sucesso.");
                placaField.clear();
            } else {
                AlertUtils.showError(placaField.getScene().getWindow(), "Nenhuma retirada encontrada", null,
                        "Nenhuma retirada em aberto encontrada para essa placa.");
                statusLabel.setText("Nenhuma retirada em aberto encontrada para essa placa.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            AlertUtils.showError(placaField.getScene().getWindow(), "Erro ao registrar devolução", null, e.getMessage());
            statusLabel.setText("Erro: " + e.getMessage());
        }
    }
}
