package vista;

import javax.swing.JOptionPane;

public class AcercaDe {

    public void setVisible(boolean v) {
        if (v) {
            JOptionPane.showMessageDialog(null,
                    "Nombre: Juan Esteban Navarro \n Programa: ADSO\n Año: 2026\n Proyecto: MVC_IMC");
        }
    }
}