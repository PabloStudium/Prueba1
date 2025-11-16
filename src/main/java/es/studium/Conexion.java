package es.studium;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexion {
	private Connection dbcon;
	private Statement sentencia;

	public Conexion() {
		String url = "";
		String db = "";
		String user = "";
		String pass = "";

		try (InputStream input = getClass().getResourceAsStream("/conexion.txt");
				BufferedReader br = new BufferedReader(new InputStreamReader(input))) {

			if (input == null) {
				throw new IOException("No se encontró el archivo 'conexion.txt' en resources.");
			}

			url = br.readLine();
			db = br.readLine();
			user = br.readLine();
			pass = br.readLine();

		} catch (IOException e) {
			System.out.println(e.getMessage());
		}

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbcon = DriverManager.getConnection(url + db, user, pass);
			sentencia = dbcon.createStatement();
			System.out.println("Conexión establecida correctamente.");
		} catch (ClassNotFoundException e) {
			System.out.println(e.getMessage());
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}

	public void insertar(String tabla, String campos, String valores) {
		String sql = "INSERT INTO " + tabla + " (" + campos + ") VALUES (" + valores + ")";
		try {
			sentencia.executeUpdate(sql);
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}

	public void consulta(String tabla, String campos) {
		String sql = "SELECT " + campos + " FROM " + tabla;
		try {
			ResultSet resultado = sentencia.executeQuery(sql);
			int numColumnas = resultado.getMetaData().getColumnCount();

			while (resultado.next()) {
				for (int i = 1; i <= numColumnas; i++) {
					System.out.print(resultado.getString(i) + " ");
				}
				System.out.println();
			}
			resultado.close();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}

	public void cerrar() {
		try {
			if (sentencia != null)
				sentencia.close();
			if (dbcon != null)
				dbcon.close();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}

	public int insertarAlumno(Alumno alumno) {

		String sql = "INSERT INTO alumnos VALUES (null, '" + alumno.getNombre() + "', '" + alumno.getApellidos() + "');";
		try {
			sentencia.executeUpdate(sql);
			ResultSet res = sentencia.executeQuery("SELECT id FROM alumnos WHERE nombre = '"+alumno.getNombre()+"' AND "
					+ "apellidos = '"+alumno.getApellidos()+"';");
			System.out.println("SELECT id FROM alumnos WHERE nombre = '"+alumno.getNombre()+"' AND "
					+ "apellidos = '"+alumno.getApellidos()+"';");
			res.next();
			return res.getInt("id");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			return -1;
		}
	}

	public void insertarProfesor(Profesor profesor) {

		String sql = "INSERT INTO profesores VALUES (null, '" + profesor.getNombre() + "', '" + profesor.getApellidos() + "');";
		try {
			sentencia.executeUpdate(sql);
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}
	
	public void insertarAsignatura(Asignatura asignatura) {

		String sql = "INSERT INTO asignaturas VALUES (null, '" + asignatura.getNombre() + "', '" + asignatura.getProfesor().getId() + "');";
		try {
			sentencia.executeUpdate(sql);
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}
	
	public void matricular(Alumno alumno, Asignatura asignatura) {
		String sql = "INSERT INTO matriculas VALUES (null, '" + alumno.getId() + "', '" + asignatura.getId() + "');";
		System.out.println(sql);
		try {
			sentencia.executeUpdate(sql);
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}
}