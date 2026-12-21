package pe.clinica;

public class Paciente {
    private String nombre;
    private String dni;
    public String obtenerResumen() { return nombre + " - " + dni; }
}
