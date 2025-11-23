/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.xmltoinserts.components;

import javafx.scene.layout.VBox;


import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.control.Label;

import java.io.File;
import java.util.List;

/**
 *
 * @author Diego Pérez
 */
public class FileDropZone extends VBox {

    private Label label;
    public  FileDropZone(){
        super();
        label = new Label("Arrastra el archivo aquí");
        label.setStyle("-fx-font-size: 16px; -fx-text-fill: gray;");
        this.setStyle("-fx-border-color: #aaa; -fx-border-width: 2; -fx-padding: 20; -fx-alignment: center;");

        this.getChildren().add(label);
        // Cuando arrastran algo encima
        this.setOnDragOver(event -> {
            if (event.getGestureSource() != this &&
                event.getDragboard().hasFiles()) {
                event.acceptTransferModes(TransferMode.COPY);
            }
            event.consume();
        });

        // Cuando sueltan el archivo
        this.setOnDragDropped(event -> {
            Dragboard db = event.getDragboard();
            boolean success = false;

            if (db.hasFiles()) {
                List<File> archivos = db.getFiles();
                File archivo = archivos.get(0);

                label.setText("Archivo recibido: " + archivo.getName());

                // Aquí haces lo que necesites con el archivo
                System.out.println("Archivo soltado: " + archivo.getAbsolutePath());

                success = true;
            }

            event.setDropCompleted(success);
            event.consume();
        });
    }
}
