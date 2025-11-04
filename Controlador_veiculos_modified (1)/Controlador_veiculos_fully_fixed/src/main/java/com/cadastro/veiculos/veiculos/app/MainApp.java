package com.cadastro.veiculos.veiculos.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.InputStream;
import com.cadastro.veiculos.veiculos.service.OperatorService;
import com.cadastro.veiculos.veiculos.model.Operator;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // --- Operador padrao (login: admin / senha: 123) ---
        try {
            OperatorService opService = new OperatorService();
            if (opService.listAll().isEmpty()) {
                Operator o = new Operator();
                o.setCodigo("admin");
                o.setNome("Administrador do Sistema");
                o.setLogin("admin");
                opService.save(o, "123");
                System.out.println("Default operator created: login=admin, senha=123");
            }
        } catch (Exception e) {
            System.err.println("Warning: nao foi possivel criar operador padrao: " + e.getMessage());
        }

        FXMLLoader loader = new FXMLLoader();
        InputStream fxmlStream = getClass().getResourceAsStream("/fxml/login.fxml");
        loader.setLocation(getClass().getResource("/fxml/login.fxml"));
        Scene scene = new Scene(loader.load(fxmlStream));
        stage.setTitle("Controle de Veículos - UENP");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}
