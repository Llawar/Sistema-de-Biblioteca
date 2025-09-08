package biblioteca.logica;

import biblioteca.conexion.ConexionMySQL;
import biblioteca.modelos.Libro; // ¡Importante añadir este import!
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList; // ¡Importante añadir este import!
import java.util.List;      // ¡Importante añadir este import!
import javax.swing.JOptionPane;
/**
 * Data Access Object para la entidad Libro.
 * Contiene todos los métodos para las operaciones CRUD (Crear, Leer, Actualizar, Eliminar).
 */
public class LibroDAO {

    // Método para agregar un nuevo libro a la base de datos
    public boolean agregarLibro(String titulo, String autor, int anio) {
        String sql = "INSERT INTO libros (titulo, autor, anio, disponible) VALUES (?, ?, ?, TRUE)";
        try (Connection con = ConexionMySQL.obtenerConexion();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            
            pstmt.setString(1, titulo);
            pstmt.setString(2, autor);
            pstmt.setInt(3, anio);
            
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar el libro: " + e.getMessage());
            return false;
        }
    }

    // Método para modificar un libro existente
    public boolean modificarLibro(int id, String titulo, String autor, int anio) {
        String sql = "UPDATE libros SET titulo = ?, autor = ?, anio = ? WHERE id = ?";
        try (Connection con = ConexionMySQL.obtenerConexion();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, titulo);
            pstmt.setString(2, autor);
            pstmt.setInt(3, anio);
            pstmt.setInt(4, id);

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al modificar el libro: " + e.getMessage());
            return false;
        }
    }

    // Método para eliminar un libro
    public boolean eliminarLibro(int id) {
        String sql = "DELETE FROM libros WHERE id = ?";
        try (Connection con = ConexionMySQL.obtenerConexion();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
             JOptionPane.showMessageDialog(null, "Error al eliminar el libro: " + e.getMessage());
            return false;
        }
    }
    
    // Método para actualizar la disponibilidad de un libro
    public boolean actualizarDisponibilidad(int idLibro, boolean disponible) {
        String sql = "UPDATE libros SET disponible = ? WHERE id = ?";
        try (Connection con = ConexionMySQL.obtenerConexion();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setBoolean(1, disponible);
            pstmt.setInt(2, idLibro);

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar la disponibilidad del libro: " + e.getMessage());
            return false;
        }
    }
    
    // --- AÑADIR ESTE MÉTODO DENTRO DE LibroDAO.java ---
    public ResultSet obtenerTodosLosLibros() {
        String sql = "SELECT id, titulo, autor, anio, disponible FROM libros ORDER BY id ASC";
        try {
            Connection con = ConexionMySQL.obtenerConexion();
            Statement stmt = con.createStatement();
            return stmt.executeQuery(sql);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener los libros: " + e.getMessage());
            return null;
        }
    }

    public List<Libro> obtenerLibrosDisponibles() {
        List<Libro> libros = new ArrayList<>();
        String sql = "SELECT id, titulo FROM libros WHERE disponible = TRUE ORDER BY titulo ASC";
        try (Connection con = ConexionMySQL.obtenerConexion();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                libros.add(new Libro(rs.getInt("id"), rs.getString("titulo")));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener libros disponibles: " + e.getMessage());
        }
        return libros;
    }
}