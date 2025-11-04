package com.cadastro.veiculos.veiculos.ui;

import com.cadastro.veiculos.veiculos.model.Usage;
import com.cadastro.veiculos.veiculos.model.Vehicle;
import com.cadastro.veiculos.veiculos.service.DriverService;
import com.cadastro.veiculos.veiculos.service.UsageService;
import com.cadastro.veiculos.veiculos.service.VehicleService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;



import java.time.LocalDateTime;
import java.util.Optional;

public class UsageRegisterController {

    @FXML private TextField placaField;
    @FXML private TextField cnhField;
    @FXML private Label statusLabel;

    private final VehicleService vehicleService = new VehicleService();
    private final UsageService usageService = new UsageService();
    private final DriverService driverService = new DriverService();

    @FXML
    public void onRegistrar() {
        String placa = placaField.getText().trim();
        String cnh = cnhField.getText().trim();
        if (placa.isEmpty() || cnh.isEmpty()) {
            statusLabel.setText("Preencha placa e CNH");
            return;
        }
        Optional<Vehicle> vOpt = vehicleService.findByPlaca(placa);
        if (!vOpt.isPresent()) {
            AlertUtils.showError(placaField.getScene().getWindow(),
                    "Veículo não encontrado", null, "Nenhum veículo com a placa " + placa + " encontrado.");
            statusLabel.setText("Veículo não encontrado.");
            return;
        }

        // **VERIFICAÇÃO ADICIONAL**: existe motorista com essa CNH no banco?
        if (!driverService.existsByCnh(cnh)) {
            AlertUtils.showError(cnhField.getScene().getWindow(),
                    "Motorista não cadastrado", null,
                    "Nenhum motorista com CNH " + cnh + " foi encontrado no banco de dados.\n" +
                            "Cadastre o motorista antes de registrar a retirada.");
            statusLabel.setText("Motorista não cadastrado.");
            return;
        }



        // verificar se já existe uma retirada em aberto para esse veículo
        String vehicleId = vOpt.get().getId();
        boolean vehEmUso = usageService.listByVehicleId(vehicleId).stream()
                .anyMatch(usg -> usg.getDataHoraDevolucao() == null);

        if (vehEmUso) {
            AlertUtils.showError(placaField.getScene().getWindow(), "Veículo em uso", null,
                    "Este veículo já possui uma retirada em aberto e não pode ser retirado novamente.");
            statusLabel.setText("Veículo já retirado (em uso)");
            return;
        }
        Usage u = new Usage();
        u.setVehicleId(vOpt.get().getId());
        u.setDriverId(cnh); // here we store cnh as driver identifier for simplicity
        u.setDataHoraRetirada(LocalDateTime.now());
        usageService.save(u);
        AlertUtils.showInfo(placaField.getScene().getWindow(), "Retirada registrada", null,
                "Retirada registrada em " + u.getDataHoraRetirada().toString());
        statusLabel.setText("Retirada registrada em " + u.getDataHoraRetirada().toString());
    }
}
