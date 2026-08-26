package com.example.javafxproject.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public class ButtonController {
    @FXML
    Button buttonSair;

    @FXML public void alerta(){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Saindo...");
        alert.setHeaderText("Você tá saindo do programa");
        alert.setContentText("Ei manin, vai sair mesmo?");
        Optional<ButtonType> resultado = alert.showAndWait();

        if(resultado.isPresent() && resultado.get() == ButtonType.OK){
            Platform.exit();
        }
    }
}
