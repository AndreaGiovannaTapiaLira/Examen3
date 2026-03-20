package com.example.examen;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.*;

public class HelloController {
    @FXML
    private Label Resultado;
    @FXML
    private Circle Circulo;
    @FXML
    private Rectangle Rectangulo;
    @FXML
    private Rectangle Cuadrado;
    @FXML
    private double LadoRadioBase;
    @FXML
    private double Altura;

    @FXML
    protected void onCirculoclick() {
        Circulo.setVisible(true);
        Rectangulo.setVisible(false);
        Cuadrado.setVisible(false);
    }
    @FXML
    protected void onRectanguloclick() {
        Rectangulo.setVisible(true);
        Circulo.setVisible(false);
        Cuadrado.setVisible(false);
    }
    @FXML
    protected void onCuadradoclick() {
        Cuadrado.setVisible(true);
        Rectangulo.setVisible(false);
        Circulo.setVisible(false);
    }
    @FXML
    protected void onAreaclick() {
        double resultado = Double.parseDouble("El área es de: " + Resultado);
        if (LadoRadioBase == 0){
            LadoRadioBase = Double.parseDouble("No puedes introducir 0.");
        }else if (Altura == 0){
            Altura = Double.parseDouble("No puedes introducir 0.");
        }
        resultado = LadoRadioBase * Altura;
        resultado = LadoRadioBase * LadoRadioBase;
        resultado = 3.1416 * (LadoRadioBase * LadoRadioBase);

    }
}