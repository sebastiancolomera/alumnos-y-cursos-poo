public class Alumno {
    private String matricula;
    private String nombre;
    private String apellido;
    private String carrera;

    public Alumno(String matricula, String nombre, String apellido,String carrera) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.carrera = carrera;
    }

    public String getMatricula() {return matricula;}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public String getApellido() {return apellido;}
    public void setApellido(String apellido) {this.apellido = apellido;}
    public String getCarrera() {return carrera;}
    public void setCarrera(String carrera) {this.carrera = carrera;}

     @Override
    public String toString() {
        return "Matrícula [" + matricula + "], Nombre: " + nombre + " " + apellido + ", Carrera: " + carrera;
     }
}
