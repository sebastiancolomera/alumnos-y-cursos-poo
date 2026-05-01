import java.util.ArrayList;

public class Curso {
    private final String nombre;
    private final String codigo;
    private final ArrayList<Alumno> alumnos;

    public Curso(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.alumnos = new ArrayList<>();
    }

    public boolean perteneceAlCurso(String matriculaBuscada) {
        for (Alumno alumnoActual : alumnos) {
            if (alumnoActual.getMatricula().equals(matriculaBuscada)) return true;
        }
        return false;
    }

    public boolean inscribirAlumno(Alumno nuevoAlumno) {
        if (perteneceAlCurso(nuevoAlumno.getMatricula())) return false;
        return alumnos.add(nuevoAlumno);
    }

    public boolean eliminarAlumno(String matriculaEliminar) {
        for (int iAlumno = 0; iAlumno < alumnos.size(); iAlumno++) {
            if (alumnos.get(iAlumno).getMatricula().equals(matriculaEliminar)) {
                alumnos.remove(iAlumno);
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        String cabecera = "=== Curso: " + nombre + " (" + codigo + ") ===\n";
        return cabecera + "Total alumnos: " + alumnos.size() + "\n" + obtenerListaAlumnosStr();
    }

    private String obtenerListaAlumnosStr() {
        if (alumnos.isEmpty()) return "No hay alumnos inscritos.\n";
        StringBuilder textoAlumnos = new StringBuilder();
        for (Alumno alumnoActual : alumnos) {
            textoAlumnos.append("- ").append(alumnoActual.toString()).append("\n");
        }
        return textoAlumnos.toString();
    }
}