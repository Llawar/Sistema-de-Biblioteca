package biblioteca.logica;

import biblioteca.conexion.ConexionMySQL;
import biblioteca.modelos.Usuario; // ¡Importante añadir este import!
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList; // ¡Importante añadir este import!
import java.util.List;      // ¡Importante añadir este import!

/**
 * Data Access Object para la entidad Usuario.
 */
public class UsuarioDAO {

    // Método para agregar un nuevo usuario
    public boolean agregarUsuario(String nombre, String correo, String telefono) {
        String sql = "INSERT INTO usuarios (nombre, correo, telefono) VALUES (?, ?, ?)";
        try (Connection con = ConexionMySQL.obtenerConexion();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            
            pstmt.setString(1, nombre);
            pstmt.setString(2, correo);
            pstmt.setString(3, telefono);
            
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar el usuario: " + e.getMessage());
            return false;
        }
    }

    // Método para modificar un usuario existente
    public boolean modificarUsuario(int id, String nombre, String correo, String telefono) {
        String sql = "UPDATE usuarios SET nombre = ?, correo = ?, telefono = ? WHERE id = ?";
        try (Connection con = ConexionMySQL.obtenerConexion();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, nombre);
            pstmt.setString(2, correo);
            pstmt.setString(3, telefono);
            pstmt.setInt(4, id);

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al modificar el usuario: " + e.getMessage());
            return false;
        }
    }

    // Método para eliminar un usuario
    public boolean eliminarUsuario(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try (Connection con = ConexionMySQL.obtenerConexion();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar el usuario: " + e.getMessage());
            return false;
        }
    }
    
    public ResultSet obtenerTodosLosUsuarios() {
    String sql = "SELECT id, nombre, correo, telefono FROM usuarios ORDER BY id ASC";
    try {
        Connection con = ConexionMySQL.obtenerConexion();
        Statement stmt = con.createStatement();
        return stmt.executeQuery(sql);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al obtener los usuarios: " + e.getMessage());
        return null;
        }
    }

    public List<Usuario> obtenerListaUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT id, nombre FROM usuarios ORDER BY nombre ASC";
        try (Connection con = ConexionMySQL.obtenerConexion();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                usuarios.add(new Usuario(rs.getInt("id"), rs.getString("nombre")));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener lista de usuarios: " + e.getMessage());
        }
        return usuarios;
    }
}