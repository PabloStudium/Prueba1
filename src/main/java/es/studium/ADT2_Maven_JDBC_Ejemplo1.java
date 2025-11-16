package es.studium;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ADT2_Maven_JDBC_Ejemplo1 {
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String sourceURL = "jdbc:mysql://localhost/instituto";
			Connection dbcon = DriverManager.getConnection(sourceURL, "phpuser", "Studium2025");
			Statement sentencia = dbcon.createStatement();

			String enunciado = "consultar datos de las 3 tablas separando los bloques en clases";

			String alta = "INSERT INTO profesores ( nombre, apellidos) VALUES ('Pablo', 'González Núñez')";
			sentencia.executeUpdate(alta);

			// Mostrar los datos

			ResultSet resultado = sentencia.executeQuery("SELECT * FROM profesores");
			while (resultado.next()) {
				System.out.println(resultado.getInt("id") + " " + resultado.getString("nombre") + " "
						+ resultado.getString("apellidos"));
			}

// resultado.close();
// sentencia.close();
// Cerramos la conexión. Al cerrar la conexión se cierran también los
// recursos dependientes(Statement y ResultSet). No obstante, se
// recomienda cerrarlos de forma explícita descomentando las
// líneas anteriores en rojo.
			dbcon.close();
		} catch (ClassNotFoundException cnf) {
			System.out.println("Driver erróneo " + cnf);
		} catch (SQLException sqle) {
			System.out.println("Error de SQL " + sqle);
		}

	}
}