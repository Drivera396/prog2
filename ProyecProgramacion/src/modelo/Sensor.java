package modelo;

public class Sensor {

    private FuenteDatos fuente;
    private int posicion;

    public Sensor(FuenteDatos fuente) {
        this.fuente = fuente;
        this.posicion = 0;
    }

    public double leerSenal() throws Exception {
        double valor = fuente.obtenerDato(posicion);
        posicion++;

        if (posicion >= fuente.cantidadDatos()) {
            posicion = 0;
        }

        return valor;
    }
}
