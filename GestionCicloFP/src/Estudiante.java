public class Estudiante {

    private String nombre;
    private int id;
    private int edad;

    public Estudiante(String nombre, int id, int edad) {
        this.nombre = nombre;
        this.id = id;
        this.edad = edad;
    }

    public String mostrarEstudiante() {
        return "NOMBRE: " + nombre + " | ID: " + id + " | EDAD: " + edad;
    }
}