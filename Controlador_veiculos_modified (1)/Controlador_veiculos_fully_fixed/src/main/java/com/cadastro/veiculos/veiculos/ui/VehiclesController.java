package com.cadastro.veiculos.veiculos.ui;

import com.cadastro.veiculos.veiculos.model.Vehicle;
import com.cadastro.veiculos.veiculos.service.VehicleService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import com.cadastro.veiculos.veiculos.ui.AlertUtils;
import java.util.List;

public class VehiclesController {

    @FXML private TableView<Vehicle> table;
    @FXML private TableColumn<Vehicle, String> colPlaca;
    @FXML private TableColumn<Vehicle, String> colMarca;
    @FXML private TableColumn<Vehicle, String> colModelo;
    @FXML private TextField filterPlaca;

    private final VehicleService service = new VehicleService();

    @FXML
    public void initialize() {
        colPlaca.setCellValueFactory(cd -> new javafx.beans.property.SimpleStringProperty(cd.getValue().getPlaca()));
        colMarca.setCellValueFactory(cd -> new javafx.beans.property.SimpleStringProperty(cd.getValue().getMarca()));
        colModelo.setCellValueFactory(cd -> new javafx.beans.property.SimpleStringProperty(cd.getValue().getModelo()));
        refreshTable();
    }

    private void refreshTable() {
        List<Vehicle> list = service.listAll();
        table.setItems(FXCollections.observableArrayList(list));
    }

    @FXML
    public void onFilter() {
        String placa = filterPlaca.getText().trim();
        if (placa.isEmpty()) { refreshTable(); return; }
        service.findByPlaca(placa).ifPresent(v -> table.setItems(FXCollections.observableArrayList(v)));
    }

    @FXML
    public void onNew() {
        TextInputDialog dlg = new TextInputDialog();
        dlg.setTitle("Novo veículo");
        dlg.setHeaderText("Informe: MARCA,MODELO,PLACA separados por vírgula");
        dlg.setContentText("Ex: Fiat,Uno,ABC-1234");
        dlg.showAndWait().ifPresent(s -> {

            String[] parts = s.split(",");
            if (parts.length >= 3) {
                String marca = parts[0].trim();
                String modelo = parts[1].trim();
                String placa  = parts[2].trim();

                // checagem de placa duplicada (usa service.findByPlaca)
                if (service.findByPlaca(placa).isPresent()) {
                    AlertUtils.showError(table.getScene().getWindow(), "Veículo já cadastrado", null,
                            "Já existe um veículo com a placa: " + placa);
                    return; // sai do lambda - não cadastra
                }

                Vehicle v = new Vehicle(marca, modelo, placa);
                service.save(v);
                refreshTable();

                // opcional: confirmacao
                AlertUtils.showInfo(table.getScene().getWindow(), "Veículo salvo", null, "Veículo salvo com sucesso.");
            } else {
                Alert a = new Alert(Alert.AlertType.ERROR, "Formato inválido");
                a.showAndWait();
            }

        });
    }
}
