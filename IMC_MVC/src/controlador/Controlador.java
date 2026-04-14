package controlador;

import modelo.Persona;

public class Controlador {

    Persona p;

    public void crearPersona(String nombre, int edad, double peso, double estatura) {
        p = new Persona(nombre, edad, peso, estatura);
    }

    public Persona getPersona() {
        return p;
    }
}