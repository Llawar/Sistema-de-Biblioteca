package biblioteca.logica;

import biblioteca.conexion.ConexionMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement; // ¡Importante añadir este import!
import javax.swing.JOptionPane;

/**
 * Data Access Object para la entidad Préstamo.
 * Incluye las validaciones y reglas de negocio.
 */
public class PrestamoDAO {

    // Método para contar los préstamos activos (no devueltos) de un usuario
    public int contarPrestamosActivos(int idUsuario) {
        String sql = "SELECT COUNT(id) FROM prestamos WHERE id_usuario = ? AND fecha_devolucion IS NULL";
        try (Connection con = ConexionMySQL.obtenerConexion();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            
            pstmt.setInt(1, idUsuario);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al contar préstamos: " + e.getMessage());
        }
        return 0; // Retorna 0 si hay un error o no encuentra nada
    }

    // Método para registrar un nuevo préstamo
    public boolean registrarPrestamo(int idLibro, int idUsuario) {
        String sql = "INSERT INTO prestamos (id_libro, id_usuario, fecha_prestamo) VALUES (?, ?, CURDATE())";
        try (Connection con = ConexionMySQL.obtenerConexion();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            
            pstmt.setInt(1, idLibro);
            pstmt.setInt(2, idUsuario);
            
            int filasAfectadas = pstmt.executeUpdate();
            
            // Si el préstamo se insertó, actualizamos la disponibilidad del libro
            if (filasAfectadas > 0) {
                LibroDAO libroDAO = new LibroDAO();
                return libroDAO.actualizarDisponibilidad(idLibro, false); // false = no disponible
            }
            return false;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar el préstamo: " + e.getMessage());
            return false;
        }
    }

    // Método para registrar la devolución de un libro
    public boolean registrarDevolucion(int idPrestamo, int idLibro) {
        String sql = "UPDATE prestamos SET fecha_devolucion = CURDATE() WHERE id = ?";
        try (Connection con = ConexionMySQL.obtenerConexion();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idPrestamo);
            int filasAfectadas = pstmt.executeUpdate();

            // Si la devolución se registró, actualizamos la disponibilidad del libro
            if (filasAfectadas > 0) {
                LibroDAO libroDAO = new LibroDAO();
                return libroDAO.actualizarDisponibilidad(idLibro, true); // true = disponible
            }
            return false;
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar la devolución: " + e.getMessage());
            return false;
        }
    }

    public ResultSet obtenerTodosLosPrestamosDetallados() {
        // La consulta SQL usa JOIN para combinar las 3 tablas
        String sql = "SELECT p.id, u.nombre, l.titulo, p.fecha_prestamo, p.fecha_devolucion, p.id_libro " +
                     "FROM prestamos p " +
                     "JOIN usuarios u ON p.id_usuario = u.id " +
                     "JOIN libros l ON p.id_libro = l.id " +
                     "ORDER BY p.id DESC"; // Ordenamos por ID descendente para ver los más nuevos primero
        try {
            Connection con = ConexionMySQL.obtenerConexion();
            Statement stmt = con.createStatement();
            return stmt.executeQuery(sql);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener los préstamos: " + e.getMessage());
            return null;
        }
    }
}