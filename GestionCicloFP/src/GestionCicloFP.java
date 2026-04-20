import java.util.ArrayList;

public class GestionCicloFP {

    private ArrayList<Estudiante> estudiantes = new ArrayList<>();
    private ArrayList<Ciclo> ciclos = new ArrayList<>();

    public void añadirEstudiante(String nombre, int id, int edad) {
        estudiantes.add(new Estudiante(nombre, id, edad));
    }

    public void añadirCiclo(String nombreCiclo) {
        ciclos.add(new Ciclo(nombreCiclo));
    }

    public void matricularEstudiante(int idEstudiante, String nombreCiclo) {

        Estudiante estudianteBuscado = null;
        Ciclo cicloEncontrado = null;

        for (Estudiante e : estudiantes) {
            if (e.getId() == idEstudiante) {
                estudianteBuscado = e;
                break;
            }
        }

        for (Ciclo c : ciclos) {
            if (c.getNombre().equals(nombreCiclo)) {
                cicloEncontrado = c;
                break;
            }
        }

        if (estudianteBuscado != null && cicloEncontrado != null) {
            cicloEncontrado.añadirEstudiante(estudianteBuscado);
        }
    }

    public void mostrarCiclos() {
        for (Ciclo c : ciclos) {
            System.out.println(c.mostrarCiclo());
        }
    }

    public static void main(String[] args) {

        GestionCicloFP gestion = new GestionCicloFP();

        gestion.añadirEstudiante("ALICIA", 1, 20);
        gestion.añadirEstudiante("ROBERTO", 2, 22);

        gestion.añadirCiclo("DAW");
        gestion.añadirCiclo("ASIR");

        gestion.matricularEstudiante(1, "DAW");
        gestion.matricularEstudiante(2, "ASIR");

        gestion.mostrarCiclos();
    }
}