package com.gef.hotel.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ClientePersistenciaGEF {

	private static final String url = "jdbc:mysql://localhost:3306/hotelGEF";
	private static final String login = "root";
	private static final String password = "Studium2024;";
	String sentencia = "";

	Connection connection = null;
	Statement statement = null;
	ResultSet rs = null;

	public static Connection conectar() {
        try {
            return DriverManager.getConnection(url, login, password);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

	public static boolean crearCliente(String nombre, String apellidos, String email, String dni, String clave) {

	    boolean altaCorrecta = false;
	    String sentencia = "INSERT INTO clienteGEF (nombre, apellidos, email, dni, clave) " +
	                       "VALUES ('" + nombre + "', '" + apellidos + "', '" + email + "', '" + dni + "', '" + clave + "')";

	    try (Connection conexion = conectar();
	         Statement statement = conexion.createStatement()) {

	        statement.executeUpdate(sentencia);
	        altaCorrecta = true;

	    } catch (SQLException e) {
	        e.printStackTrace();
	        altaCorrecta = false;
	    }

	    return altaCorrecta;
	}
	public static String leerCliente(int idCliente, String campo)
	{
		/* Devuelve el valor de la columna "campo" del cliente identificado por
    		"idCliente" */
		
		String valor = null;
		String sentencia = "SELECT " + campo + " FROM clienteGEF WHERE idCliente = " + idCliente;
		
		 try (Connection conexion = conectar();
		         Statement statement = conexion.createStatement();
		         ResultSet rs = statement.executeQuery(sentencia)) {

		        if (rs.next()) {
		            valor = rs.getString(campo);
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    return valor;
	}
	public static boolean actualizarCliente(int idCliente, String campo, String nuevoValor)
	{
		/* Actualiza el valor de la columna "campo" del cliente identificado por
    		"idCliente". Devuelve true si se ha logrado actualizar. */
		
		  boolean actualizado = false;
	        String sentencia = "UPDATE clienteGEF SET " + campo + " = '" + nuevoValor + "' WHERE idCliente = " + idCliente;
	        try (Connection conexion = conectar();
	             Statement statement = conexion.createStatement()) {

	            int filas = statement.executeUpdate(sentencia);
	            actualizado = (filas > 0);

	        } catch (SQLException e) {
	            e.printStackTrace();
	            actualizado = false;
	        }
	        return actualizado;
	}
	public static boolean eliminarCliente(int idCliente)
	{
		/* Elimina el cliente identificado por "idCliente". Devuelve true si se ha logrado
    		eliminar. */
		boolean eliminado = false;
        String sentencia = "DELETE FROM clienteGEF WHERE idCliente = " + idCliente;
        try (Connection conexion = conectar();
             Statement statement = conexion.createStatement()) {

            int filas = statement.executeUpdate(sentencia);
            eliminado = (filas > 0);

        } catch (SQLException e) {
            e.printStackTrace();
            eliminado = false;
        }
        return eliminado;
	}


}

