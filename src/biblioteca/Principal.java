package biblioteca;

import biblioteca.vistas.GestionLibros; 
import javax.swing.JFrame;
import javax.swing.UIManager;

/**
 * Clase principal que inicia la aplicación del Sistema de Biblioteca.
 * Su única función es instanciar y mostrar la ventana principal.
 */
public class Principal {

    /**
     * El método main es el punto de entrada de cualquier aplicación Java.
     * @param args Argumentos de la línea de comandos (no los usaremos).
     */
    public static void main(String[] args) {
        
        /*
         * Opcional pero recomendado:
         * Esto intenta establecer el "Look and Feel" (apariencia) de la
         * aplicación para que coincida con el sistema operativo del usuario.
         * Esto hace que las ventanas y botones se vean más "nativos".
         */
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("No se pudo establecer el Look and Feel del sistema: " + e);
        }

        /*
         * Usamos SwingUtilities.invokeLater para asegurarnos de que la
         * interfaz gráfica se cree y se actualice en el hilo correcto de Swing,
         * lo que previene problemas de concurrencia. Es una buena práctica.
         */
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                // 1. Crear una instancia de nuestra ventana de gestión de libros
                GestionLibros ventanaPrincipal = new GestionLibros();
                
                // 2. Establecer una operación de cierre por defecto.
                // Sin esta línea, la ventana se oculta pero el programa sigue corriendo.
                ventanaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                
                // 3. Darle un título a la ventana
                ventanaPrincipal.setTitle("Sistema de Gestión de Biblioteca");
                
                // 4. Centrar la ventana en la pantalla
                ventanaPrincipal.setLocationRelativeTo(null);
                
                // 5. Hacer visible la ventana
                ventanaPrincipal.setVisible(true);
            }
        });
    }
}