import java.util.ArrayList;

public class Ciclo {

    private String nombre;
    private ArrayList<Estudiante> estudiantes;

    public Ciclo(String nombre) {
        this.nombre = nombre;
        this.estudiantes = new ArrayList<>();
    }

    public void añadirEstudiante(Estudiante e) {
        estudiantes.add(e);
    }

    public String mostrarCiclo() {
        String info = "CLICLO: " + nombre + "\nLista de estudiantes:\n";

        for (Estudiante e : estudiantes) {
            info += e.mostrarEstudiante() + "\n";
        }

        return info;
    }
}
