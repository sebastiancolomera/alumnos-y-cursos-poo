public class Main {
    public static void main(String[] args) {
        VistaConsola vista = new VistaConsola();
        ControladorCurso controlador = new ControladorCurso(new Curso("Programación Orientada a Objetos", "ICC490-1"), vista);

        vista.mostrarSeparador("INICIANDO SISTEMA INTRANET UFRO");
        establecerCurso(controlador);

        vista.mostrarSeparador("REGISTRANDO ALUMNOS");
        controlador.mostrarEstadoCurso();
    }

    private static void establecerCurso(ControladorCurso ctrl) {
        ctrl.registrarNuevoAlumno(new Alumno("21458920124", "Sebastián", "Colomera", "Ingeniería Civil Informática"));
        ctrl.registrarNuevoAlumno(new Alumno("21783429924", "Sebastián", "Durán", "Ingeniería Civil Informática"));
        ctrl.registrarNuevoAlumno(new Alumno("21194528824", "Mateo", "Cortés", "Ingeniería Civil Informática"));
        ctrl.registrarNuevoAlumno(new Alumno("21908227724", "Ying", "Huang", "Ingeniería Civil Informática"));
        ctrl.registrarNuevoAlumno(new Alumno("21334726624", "Felipe", "Rain", "Ingeniería Civil Informática"));
    }
}
