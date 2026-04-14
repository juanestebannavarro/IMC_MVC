package vista;

import controlador.Controlador;

public class Main {
    public static void main(String[] args) {

        Controlador controlador = new Controlador();

        Formulario f = new Formulario(controlador);
        f.setVisible(true);
    }
}