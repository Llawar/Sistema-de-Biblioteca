package biblioteca.vistas;

import biblioteca.logica.LibroDAO;
import biblioteca.logica.PrestamoDAO;
import biblioteca.logica.UsuarioDAO;
import biblioteca.modelos.Libro;
import biblioteca.modelos.Usuario;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class GestionPrestamos extends javax.swing.JFrame {

    private DefaultTableModel modeloTabla;
    private UsuarioDAO usuarioDAO;
    private LibroDAO libroDAO;
    private PrestamoDAO prestamoDAO;

    public GestionPrestamos() {
        initComponents();
        this.usuarioDAO = new UsuarioDAO();
        this.libroDAO = new LibroDAO();
        this.prestamoDAO = new PrestamoDAO();
        
        configurarTabla();
        cargarComboBoxes();
        cargarPrestamos();
    }

    private void configurarTabla() {
        modeloTabla = new DefaultTableModel() {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        modeloTabla.addColumn("ID Préstamo");
        modeloTabla.addColumn("Usuario");
        modeloTabla.addColumn("Libro");
        modeloTabla.addColumn("Fecha Préstamo");
        modeloTabla.addColumn("Fecha Devolución");
        modeloTabla.addColumn("ID Libro"); // Columna oculta
        
        // --- CORRECCIÓN #1 ---
        // Aplicamos los métodos a la tabla (tblPrestamos) y no al scrollpane
        tblPrestamos.setModel(modeloTabla); // <-- CORREGIDO
        
        // Ocultamos la columna de ID Libro, pero la necesitamos para la devolución
        tblPrestamos.getColumnModel().getColumn(5).setMinWidth(0); // <-- CORREGIDO
        tblPrestamos.getColumnModel().getColumn(5).setMaxWidth(0); // <-- CORREGIDO
        tblPrestamos.getColumnModel().getColumn(5).setWidth(0);    // <-- CORREGIDO
    }
    
    private void cargarComboBoxes() {
        cmbUsuarios.removeAllItems();
        cmbLibros.removeAllItems();
        
        for (Usuario u : usuarioDAO.obtenerListaUsuarios()) {
            cmbUsuarios.addItem(u);
        }
        
        for (Libro l : libroDAO.obtenerLibrosDisponibles()) {
            cmbLibros.addItem(l);
        }
    }
    
    private void cargarPrestamos() {
        modeloTabla.setRowCount(0);
        ResultSet rs = prestamoDAO.obtenerTodosLosPrestamosDetallados();
        if (rs == null) return;

        try {
            while (rs.next()) {
                Object[] fila = new Object[6];
                fila[0] = rs.getInt("p.id");
                fila[1] = rs.getString("u.nombre");
                fila[2] = rs.getString("l.titulo");
                fila[3] = rs.getDate("p.fecha_prestamo");
                fila[4] = rs.getDate("p.fecha_devolucion");
                fila[5] = rs.getInt("p.id_libro");
                modeloTabla.addRow(fila);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar préstamos: " + e.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        cmbUsuarios = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        cmbLibros = new javax.swing.JComboBox<>();
        btnPrestar = new javax.swing.JButton();
        btnDevolver = new javax.swing.JButton();
        scrollPanePrestamos = new javax.swing.JScrollPane();
        tblPrestamos = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Usuario:");

        jLabel2.setText("Libro Disponible");

        btnPrestar.setText("Registrar Prestamo");
        btnPrestar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrestarActionPerformed(evt);
            }
        });

        btnDevolver.setText("Registrar Devolucion");
        btnDevolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDevolverActionPerformed(evt);
            }
        });

        tblPrestamos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Usuario", "Libro", "F. Prestamo", "F. Devolucion"
            }
        ));
        scrollPanePrestamos.setViewportView(tblPrestamos);

        jLabel3.setText("Historial de Prestamos:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrollPanePrestamos, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 524, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(109, 109, 109)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel1)
                                        .addGap(69, 69, 69)
                                        .addComponent(cmbUsuarios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(cmbLibros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnDevolver)
                        .addGap(89, 89, 89))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnPrestar)
                        .addGap(97, 97, 97))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cmbUsuarios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbLibros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addComponent(btnPrestar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 23, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(scrollPanePrestamos, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(btnDevolver)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPrestarActionPerformed(java.awt.event.ActionEvent evt) {                                           
        Usuario usuarioSeleccionado = (Usuario) cmbUsuarios.getSelectedItem();
        Libro libroSeleccionado = (Libro) cmbLibros.getSelectedItem();

        if (usuarioSeleccionado == null || libroSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un usuario y un libro.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idUsuario = usuarioSeleccionado.getId();
        int idLibro = libroSeleccionado.getId();
        
        int prestamosActivos = prestamoDAO.contarPrestamosActivos(idUsuario);
        if (prestamosActivos >= 3) {
            JOptionPane.showMessageDialog(this, "Este usuario ya tiene 3 préstamos activos y no puede solicitar más.", "Límite Alcanzado", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (prestamoDAO.registrarPrestamo(idLibro, idUsuario)) {
            JOptionPane.showMessageDialog(this, "Préstamo registrado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            cargarPrestamos();
            cargarComboBoxes();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar el préstamo.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }                                          

    private void btnDevolverActionPerformed(java.awt.event.ActionEvent evt) {                                            
        // --- CORRECCIÓN #1 ---
        // Usamos la tabla (tblPrestamos) para obtener la fila seleccionada y los valores.
        int filaSeleccionada = tblPrestamos.getSelectedRow(); // <-- CORREGIDO
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un préstamo de la tabla para devolver.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (tblPrestamos.getValueAt(filaSeleccionada, 4) != null) { // <-- CORREGIDO
            JOptionPane.showMessageDialog(this, "Este libro ya ha sido devuelto.", "Información", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int idPrestamo = (int) tblPrestamos.getValueAt(filaSeleccionada, 0); // <-- CORREGIDO
        int idLibro = (int) tblPrestamos.getValueAt(filaSeleccionada, 5);    // <-- CORREGIDO
        
        if (prestamoDAO.registrarDevolucion(idPrestamo, idLibro)) {
            JOptionPane.showMessageDialog(this, "Devolución registrada exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            cargarPrestamos();
            cargarComboBoxes();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar la devolución.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } 

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDevolver;
    private javax.swing.JButton btnPrestar;
    private javax.swing.JComboBox<Libro> cmbLibros;
    private javax.swing.JComboBox<Usuario> cmbUsuarios;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane scrollPanePrestamos;
    private javax.swing.JTable tblPrestamos;
    // End of variables declaration//GEN-END:variables
}
