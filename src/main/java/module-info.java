module ec.edu.espoch.listaenlazadasimplefx {
    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.listaenlazadasimplefx to javafx.fxml;
    opens ec.edu.espoch.listaenlazadasimplefx.controller to javafx.fxml;
    exports ec.edu.espoch.listaenlazadasimplefx;
    exports ec.edu.espoch.listaenlazadasimplefx.controller;
    exports ec.edu.espoch.listaenlazadasimplefx.modelo;
    exports ec.edu.espoch.listaenlazadasimplefx.vista;
}
