package com.cadastro.veiculos.veiculos.ui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

import java.io.InputStream;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.cadastro.veiculos.veiculos.model.Operator;

public class MainController {

    @FXML private StackPane centerPane;
    @FXML private Button registerOperatorBtn;

    @FXML
    public void openVeiculos() {
        loadView("/fxml/vehicles.fxml");
    }

    @FXML
    public void openRegistrar() {
        loadView("/fxml/usage_register.fxml");
    }

    @FXML
    public void openListar() {
        loadView("/fxml/usage_list.fxml");
    }

    @FXML
    public void openRegisterDriver() {
        loadView("/fxml/driver_register.fxml");
    }

    @FXML
    public void openRegisterOperator() {
        loadView("/fxml/operator_register.fxml");
    }

    @FXML
    private void openRegisterReturn() {
        loadView("/fxml/usage_return.fxml");
    }

    @FXML
    private void openDriverList() {
        loadView("/fxml/driver_list.fxml");
    }

    @FXML
    public void logout() {
        // return to login
        try {
            FXMLLoader loader = new FXMLLoader();
            InputStream is = getClass().getResourceAsStream("/fxml/login.fxml");
            loader.setLocation(getClass().getResource("/fxml/login.fxml"));
            Node node = loader.load(is);
            centerPane.getScene().setRoot((Parent) node);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadView(String resource) {
        try {
            FXMLLoader loader = new FXMLLoader();
            InputStream is = getClass().getResourceAsStream(resource);
            loader.setLocation(getClass().getResource(resource));
            Node node = loader.load(is);
            centerPane.getChildren().setAll(node);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


// called from LoginController after successful login
public void setCurrentOperator(Operator op) {
    // hide operator registration button if not admin
    if (op == null || !"admin".equals(op.getLogin())) {
        if (registerOperatorBtn != null) registerOperatorBtn.setVisible(false);
    }
}

void main() {
}
}