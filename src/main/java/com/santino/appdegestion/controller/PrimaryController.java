package com.santino.appdegestion.controller;



import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import java.io.IOException;



public class PrimaryController {

   @FXML
    private void onVerStock(ActionEvent event) throws IOException {
        cambiarVista(event, "/com/santino/appdegestion/verStock.fxml");
    }

    @FXML
    private void onCargarMaterial(ActionEvent event) throws IOException {
        cambiarVista(event, "/com/santino/appdegestion/cargarMaterial.fxml");
    }

    private void cambiarVista(ActionEvent event, String fxml) throws IOException {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource(fxml));
        stage.setScene(new Scene(root));
        stage.show();
    }
}
