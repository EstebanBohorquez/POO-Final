package app;

import controlador.ControladorMediCitas;
import modelo.CentroMedico;
import vista.VentanaMediCitas;

public class Main {
    public static void main(String[] args) {
        CentroMedico modelo = new CentroMedico();
        VentanaMediCitas vista = new VentanaMediCitas();
        ControladorMediCitas controlador = new ControladorMediCitas(modelo, vista);
        controlador.iniciar();
    }
}
