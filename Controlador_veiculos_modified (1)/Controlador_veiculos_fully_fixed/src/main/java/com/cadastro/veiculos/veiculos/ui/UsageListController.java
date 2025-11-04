package com.cadastro.veiculos.veiculos.ui;

import com.cadastro.veiculos.veiculos.model.Usage;
import com.cadastro.veiculos.veiculos.model.Vehicle;
import com.cadastro.veiculos.veiculos.service.UsageService;
import com.cadastro.veiculos.veiculos.service.VehicleService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

public class UsageListController {

    @FXML private TextField placaField;
    @FXML private TextField dateField;
    @FXML private TableView<Usage> table;
    @FXML private TableColumn<Usage,String> colRetirada;
    @FXML private TableColumn<Usage,String> colDevolucao;
    @FXML private TableColumn<Usage,String> colMotorista;

    private final UsageService usageService = new UsageService();
    private final VehicleService vehicleService = new VehicleService();

    @FXML
    public void initialize() {
        colRetirada.setCellValueFactory(cd -> new javafx.beans.property.SimpleStringProperty(
                cd.getValue().getDataHoraRetirada() != null ? cd.getValue().getDataHoraRetirada().toString() : ""));
        colDevolucao.setCellValueFactory(cd -> new javafx.beans.property.SimpleStringProperty(
                cd.getValue().getDataHoraDevolucao() != null ? cd.getValue().getDataHoraDevolucao().toString() : ""));
        colMotorista.setCellValueFactory(cd -> new javafx.beans.property.SimpleStringProperty(cd.getValue().getDriverId()));
    }

    @FXML
    public void onBuscar() {
        String placa = placaField.getText().trim();
        if (placa.isEmpty()) return;
        Optional<Vehicle> v = vehicleService.findByPlaca(placa);
        if (!v.isPresent()) {
            table.setItems(FXCollections.observableArrayList());
            return;
        }
        List<Usage> list = usageService.listByVehicleId(v.get().getId());
        table.setItems(FXCollections.observableArrayList(list));
    }

    @FXML
    public void onBuscarPorData() {
        String s = dateField.getText().trim();
        if (s.isEmpty()) return;
        try {
            LocalDate d = LocalDate.parse(s);
            List<Usage> list = usageService.listByDate(d);
            table.setItems(FXCollections.observableArrayList(list));
        } catch (DateTimeParseException ex) {
            Alert a = new Alert(Alert.AlertType.ERROR, "Data inválida. Use YYYY-MM-DD");
            a.showAndWait();
        }
    }
}
