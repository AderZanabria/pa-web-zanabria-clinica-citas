package pe.clinica;

public class Paciente {
    private String nombre;
    private String dni;
    public String obtenerResumen() { return nombre + " - " + dni; }
    public boolean validarDni() { return dni != null && dni.matches("\\d{8}"); }
    public boolean validarNombre() { return nombre != null && !nombre.trim().isEmpty(); }
}
