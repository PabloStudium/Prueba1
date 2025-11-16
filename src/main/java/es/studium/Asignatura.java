package es.studium;

public class Asignatura {

	private int id;
	private String nombre;
	private Profesor profesor;

	public Asignatura(String nombre, Profesor profesor) {
		this.nombre = nombre;
		this.profesor = profesor;
	}

	public Asignatura(int id, String nombre, Profesor profesor) {
		this.id = id;
		this.nombre = nombre;
		this.profesor = profesor;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Profesor getProfesor() {
		return profesor;
	}

	public void setProfesor(Profesor profesor) {
		this.profesor = profesor;
	}
}
