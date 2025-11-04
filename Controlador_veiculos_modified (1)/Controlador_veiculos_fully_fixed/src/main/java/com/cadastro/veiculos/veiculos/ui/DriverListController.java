package com.cadastro.veiculos.veiculos.ui;

import com.cadastro.veiculos.veiculos.model.Driver;
import com.cadastro.veiculos.veiculos.service.DriverService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class DriverListController {

    @FXML private TableView<Driver> tableDrivers;
    @FXML private TableColumn<Driver, String> colNome;
    @FXML private TableColumn<Driver, String> colEndereco;
    @FXML private TableColumn<Driver, String> colCNH;
    @FXML private TableColumn<Driver, String> colSetor;
    @FXML private Label statusLabel;

    private final DriverService driverService = new DriverService();

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getNome()));
        colEndereco.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getEndereco()));
        colCNH.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getCnh()));
        colSetor.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getSetor()));
        refreshList();
    }

    @FXML
    public void onRefresh() {
        refreshList();
    }

    private void refreshList() {
        try {
            List<Driver> drivers = driverService.listAll();
            ObservableList<Driver> obs = FXCollections.observableArrayList(drivers);
            tableDrivers.setItems(obs);
            statusLabel.setText("Encontrados " + drivers.size() + " motoristas.");
        } catch (Exception e) {
            e.printStackTrace();
            statusLabel.setText("Erro: " + e.getMessage());
        }
    }
}
