package biblioteca.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * Clase Singleton para gestionar la conexión a la base de datos MySQL.
 * Se asegura de que solo exista una instancia de la conexión en toda la aplicación.
 */
public class ConexionMySQL {

    // Variable para almacenar la única instancia de la conexión
    private static Connection conexion = null;

    // Datos de la conexión (constantes)
    private static final String URL = "jdbc:mysql://localhost:3306/biblioteca_db";
    private static final String USUARIO = "root"; // Usuario por defecto en XAMPP
    private static final String CONTRASENA = "";  // Contraseña vacía por defecto en XAMPP

    /**
     * Constructor privado para evitar que se creen instancias de esta clase.
     */
    private ConexionMySQL() {
    }

    /**
     * Método público y estático para obtener la instancia de la conexión.
     * Si la conexión no existe, la crea. Si ya existe, la retorna.
     * @return Objeto Connection con la conexión a la base de datos.
     */
    public static Connection obtenerConexion() {
        try {
            // --- INICIO DE LA CORRECCIÓN ---
            // Cambiamos la condición del 'if' para que compruebe dos cosas:
            // 1. Si la conexión nunca se ha creado (es null).
            // 2. Si la conexión SÍ se creó, pero ya fue cerrada.
            if (conexion == null || conexion.isClosed()) {
                // Si cualquiera de las dos condiciones es cierta, creamos una nueva conexión.
                try {
                    // 1. Cargar el driver JDBC de MySQL
                    Class.forName("com.mysql.cj.jdbc.Driver");

                    // 2. Establecer la conexión usando los datos definidos
                    conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
                    System.out.println("¡Conexión (re)establecida exitosamente!");

                } catch (ClassNotFoundException e) {
                    JOptionPane.showMessageDialog(null, "Error: No se encontró el driver de MySQL.", "Error de Driver", JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error al conectar con la base de datos.", "Error de Conexión", JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                }
            }
            // --- FIN DE LA CORRECCIÓN ---
        } catch (SQLException e) {
            // Este bloque catch es para el 'conexion.isClosed()'
            JOptionPane.showMessageDialog(null, "Error al verificar el estado de la conexión: " + e.getMessage(), "Error de Conexión", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        return conexion;
    }

    /**
     * Método para cerrar la conexión a la base de datos.
     */
    public static void cerrarConexion() {
        if (conexion != null) {
            try {
                conexion.close();
                conexion = null; // Marcar como nula para poder reabrirla si es necesario
                System.out.println("Conexión cerrada exitosamente.");
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Error al cerrar la conexión.", "Error de Conexión", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        }
    }
}