public class ControladorCurso {
    private final Curso modeloCurso;
    private final VistaConsola vistaConsola;

    public ControladorCurso(Curso modeloCurso, VistaConsola vistaConsola) {
        this.modeloCurso = modeloCurso;
        this.vistaConsola = vistaConsola;
    }

    public void registrarNuevoAlumno(Alumno alumnoNuevo) {
        if (modeloCurso.inscribirAlumno(alumnoNuevo)) {
            vistaConsola.mostrarMensaje("Alumno inscrito correctamente: " + alumnoNuevo.getMatricula());
        } else {
            vistaConsola.mostrarMensaje("Error: El alumno con matrícula " + alumnoNuevo.getMatricula() + " ya está inscrito.");
        }
    }

    public void eliminarAlumno(String matriculaEliminar) {
        if (modeloCurso.eliminarAlumno(matriculaEliminar)) {
            vistaConsola.mostrarMensaje("Alumno eliminado correctamente: " + matriculaEliminar);
        } else {
            vistaConsola.mostrarMensaje("Error: No se encontró un alumno con matrícula " + matriculaEliminar + ".");
        }
    }

    public void mostrarEstadoCurso() {
        vistaConsola.mostrarMensaje(modeloCurso.toString());
    }
}
