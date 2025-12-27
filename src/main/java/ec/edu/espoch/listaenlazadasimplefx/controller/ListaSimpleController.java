/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.listaenlazadasimplefx.controller;

import ec.edu.espoch.listaenlazadasimplefx.modelo.ListaSimpleEnlazada;
import ec.edu.espoch.listaenlazadasimplefx.vista.ListCanvas;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;

/**
 *
 * @author Admin
 */
public class ListaSimpleController {
    @FXML
    private TextField txtValue;

    @FXML
    private Label lblEstado;

    @FXML
    private StackPane canvasHolder;

    private ListaSimpleEnlazada lista;
    private ListCanvas canvas;

    @FXML
    private void initialize() {
        lista = new ListaSimpleEnlazada();

        canvas = new ListCanvas();
        canvasHolder.getChildren().add(canvas);

        actualizarVista();
    }

    @FXML
    private void insertar() {
        try {
            int valor = Integer.parseInt(txtValue.getText());
            lista.insertarInicio(valor);
            lblEstado.setText("Insertado al inicio");
            actualizarVista();
        } catch (NumberFormatException e) {
            lblEstado.setText("Valor inválido");
        }
    }

    @FXML
    private void insertarFinal() {
        try {
            int valor = Integer.parseInt(txtValue.getText());
            lista.insertarFinal(valor);
            lblEstado.setText("Insertado al final");
            actualizarVista();
        } catch (NumberFormatException e) {
            lblEstado.setText("Valor inválido");
        }
    }

    @FXML
    private void eliminar() {
        if (lista.isEmpty()) {
            lblEstado.setText("Lista vacía");
            return;
        }
        lista.eliminarInicio();
        lblEstado.setText("Eliminado inicio");
        actualizarVista();
    }

    @FXML
    private void buscar() {
        try {
            int valor = Integer.parseInt(txtValue.getText());
            int index = lista.search(valor);

            if (index >= 0) {
                canvas.setHighlightIndex(index);
                lblEstado.setText("Encontrado");
            } else {
                canvas.clearHighlight();
                lblEstado.setText("No encontrado");
            }

            canvas.render();
        } catch (NumberFormatException e) {
            lblEstado.setText("Valor inválido");
        }
    }

    @FXML
    private void actualizarVista() {
        canvas.setValues(lista.toList());
        canvas.clearHighlight();
        canvas.render();
        txtValue.clear();
    }
}
