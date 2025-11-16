package es.studium;

public class Test {
    public static void main(String[] args) {
        Conexion con = new Conexion();

        Profesor profesor1 = new Profesor(1,"Pablo", "González");
        Alumno alumno1 = new Alumno("Alumnín", "Alumñiz");
        Asignatura asignatura1 = new Asignatura(1, "Matemáticas",profesor1);
        alumno1.setId(con.insertarAlumno(alumno1));
//        con.insertarAsignatura(asignatura1);
        con.matricular(alumno1, asignatura1);

        con.cerrar();
    }
}