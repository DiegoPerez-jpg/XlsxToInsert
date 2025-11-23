package com.mycompany.xmltoinserts;

import java.io.IOException;

import com.mycompany.xmltoinserts.components.FileDropZone;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class PrimaryController {
    
    @FXML
    private FileDropZone fileDropZone;
    
    @FXML
    private Label fileTextOutput;
    
    @FXML
    private Button primaryButton;

    
    
    @FXML
    public void initialize(){

    }
    
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }

    @FXML
    private void switchToSecondary(ActionEvent event) {
    }
}