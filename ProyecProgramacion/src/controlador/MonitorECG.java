package controlador;

import modelo.Sensor;
import vista.VentanaECG;

public class MonitorECG {

    private Sensor sensor;
    private VentanaECG ventana;

    public MonitorECG(Sensor sensor, VentanaECG ventana) {
        this.sensor = sensor;
        this.ventana = ventana;
    }

    public void iniciar() {
        new Thread(() -> {
            while (true) {
                try {
                    double lectura = sensor.leerSenal();
                    ventana.actualizarLectura(lectura);
                    Thread.sleep(500);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null,
                            "Error en la lectura: " + e.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }).start();
    }
}
