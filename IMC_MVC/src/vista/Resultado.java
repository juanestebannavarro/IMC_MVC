package vista;

import javax.swing.JOptionPane;
import controlador.Controlador;
import modelo.Persona;

public class Resultado {

    private Controlador controlador;

    public Resultado(Controlador controlador) {
        this.controlador = controlador;
    }
    
    public void setVisible(boolean visible) {
        if (visible) {

            Persona p = controlador.getPersona();

            String mensaje = "Nombre: " + p.getNombre() +
                    "\nEdad: " + p.getEdad() +
                    "\nPeso: " + p.getPeso() +
                    "\nEstatura: " + p.getEstatura() +
                    "\nIMC: " + String.format("%.2f", p.calcularIMC()) +
                    "\nClasificación: " + p.clasificarIMC();

            JOptionPane.showMessageDialog(null, mensaje);

            AcercaDe a = new AcercaDe();
            a.setVisible(true);
        }
    }
}