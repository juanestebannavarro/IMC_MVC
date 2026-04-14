package vista;

import javax.swing.JOptionPane;
import controlador.Controlador;

public class Formulario {

    private Controlador controlador;

    public Formulario(Controlador controlador) {
        this.controlador = controlador;
    }

    public void setVisible(boolean visible) {
        if (visible) {

            try {
                String nombre = JOptionPane.showInputDialog("Nombre:");
                int edad = Integer.parseInt(JOptionPane.showInputDialog("Edad:"));
                double peso = Double.parseDouble(JOptionPane.showInputDialog("Peso (kg):"));
                double estatura = Double.parseDouble(JOptionPane.showInputDialog("Estatura (m):"));

                controlador.crearPersona(nombre, edad, peso, estatura);

                Resultado r = new Resultado(controlador);
                r.setVisible(true);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error en los datos");
            }
        }
    }
}