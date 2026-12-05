package models;

/**
 * Institución: Universidad Tecnológica de Torreón.
 * Carrera: Ingeniería en Desarrollo de Software.
 * Alumno: [Juan Diego Arroyo Bucio.]
 * Materia: Estructura de Datos.
 */
public class ResultadoOrdenamiento {
    private final String nombreAlgoritmo;
    private final double tiempoMs;
    private final long pasos;

    public ResultadoOrdenamiento(String nombreAlgoritmo, double tiempoMs, long pasos) {
        this.nombreAlgoritmo = nombreAlgoritmo;
        this.tiempoMs = tiempoMs;
        this.pasos = pasos;
    }

    public String getNombreAlgoritmo() {
        return nombreAlgoritmo;
    }

    public double getTiempoMs() {
        return tiempoMs;
    }

    public long getPasos() {
        return pasos;
    }
}