import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CursoTest {

    @Test
    public void testInscribirAlumnoExitosoYDuplicado() {
        Curso curso = new Curso("Programación Orientada a Objetos", "ICC490-1");
        Alumno a1 = new Alumno("21458920124", "Sebastián", "Colomera", "Ingeniería Civil Informática");

        assertTrue(curso.inscribirAlumno(a1), "El alumno debería ser inscrito correctamente.");
        assertFalse(curso.inscribirAlumno(a1), "El alumno no debería ser inscrito dos veces.");
        assertTrue(curso.perteneceAlCurso("21458920124"), "El alumno debería pertenecer al curso.");
    }

    @Test
    public void testEliminarAlumnoExitosoYNoExistente() {
        Curso curso = new Curso("Programación Orientada a Objetos", "ICC490-1");
        Alumno a1 = new Alumno("21458920124", "Sebastián", "Colomera", "Ingeniería Civil Informática");

        curso.inscribirAlumno(a1);
        assertTrue(curso.eliminarAlumno("21458920124"), "El alumno debería ser eliminado correctamente.");
        assertFalse(curso.eliminarAlumno("21783429924"), "No debería eliminar un alumno que no existe.");
        assertFalse(curso.perteneceAlCurso("21458920124"), "El alumno eliminado no debería pertenecer al curso.");
    }
}
