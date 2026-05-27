package ejercicio1;

import java.sql.*;
import java.util.ArrayList;

import ejercicio1.Cita;

public class ConsultasCita {
	
	private Connection conexion;
	
	public ConsultasCita() {
        try {
            conexion = DriverManager.getConnection(
                "jdbc:mysql://localhost/pruebaobjetiva", "root", "campusfp"
            );
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
	
    // INSERTAR CITA
    public boolean insertarCita(Cita c) {
        String sql = "INSERT INTO cita (paciente,medico,especialidad,duracionMinutos) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, c.getPaciente());
            ps.setString(2, c.getMedico());
            ps.setString(3, c.getEspecialidad());
            ps.setInt(4, c.getDuracionMinutos());
            
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error insertando: " + e.getMessage());
            return false;
        }
    }
    
 // OBTENER CITA POR ESPECIALIDAD
    public ArrayList<Cita> obtenerPorEspecialidad(String Especialidad) {
        ArrayList<Cita> lista = new ArrayList<>();
        String sql = "SELECT * FROM cita WHERE especialidad = ?";

        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1 , Especialidad);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
            	Cita p = new Cita(
                    rs.getInt("id"),
                    rs.getString("paciente"),
                    rs.getString("medico"),
                    rs.getString("especialidad"),
                    rs.getInt("duracionMinutos")
                );
                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Error consultando: " + e.getMessage());
        }

        return lista;
    }
    
  //CALCULAR DURACION MEDIA DE LAS CITAS
    public int calcularduracionMedia() {
    	int total = 0;
    	
	    	try {
	    		String consulta = "SELECT duracionMinutos, id FROM Cita";
	    	    PreparedStatement ps = conexion.prepareStatement(consulta);
	    	    ResultSet rs = ps.executeQuery();
	    	    while(rs.next()) {
	    	    	int duracionMinutos = rs.getInt("duracion");
	    	    	int id = rs.getInt("nuemro de citas");
	    	    	total = duracionMinutos * id / id;
	    	    }
	    	}catch(Exception ex) {
	    		ex.printStackTrace();
	    	}
	    	return total;  
    }
    
    
    
    
	public void insertarCita(String leerTexto, String leerTexto2, String leerTexto3, int leerEntero) {
		
		
	}
}

