package Diseños;

import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class RecepcionCompra extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RecepcionCompra.class.getName());
    private DefaultTableModel modeloTabla;

    public RecepcionCompra() {
        database.database.inicializarDatos();
        initComponents();
        configurarTabla();
        cargarCombos();
        cargarTabla();
        this.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowActivated(java.awt.event.WindowEvent e) {
                cargarCombos();
            }
        });
    }

    private void configurarTabla() {
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Fecha Recepción (YYYY-MM-DD)", "Orden Compra", "Bodega", "Trabajador"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblDatos.setModel(modeloTabla);
        tblDatos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarSeleccion();
            }
        });
    }

    private void cargarCombos() {
        Object selOrdenCompra = cmbOrdenCompra.getSelectedItem();
        cmbOrdenCompra.removeAllItems();
        for (Object item : database.database.ordenesCompra) {
            cmbOrdenCompra.addItem(item);
        }
        if (selOrdenCompra != null) {
            cmbOrdenCompra.setSelectedItem(selOrdenCompra);
        }
        Object selBodega = cmbBodega.getSelectedItem();
        cmbBodega.removeAllItems();
        for (Object item : database.database.bodegas) {
            cmbBodega.addItem(item);
        }
        if (selBodega != null) {
            cmbBodega.setSelectedItem(selBodega);
        }
        Object selTrabajador = cmbTrabajador.getSelectedItem();
        cmbTrabajador.removeAllItems();
        for (Object item : database.database.trabajadores) {
            cmbTrabajador.addItem(item);
        }
        if (selTrabajador != null) {
            cmbTrabajador.setSelectedItem(selTrabajador);
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Zapatos.RecepcionCompra item : database.database.recepcionesCompra) {
            modeloTabla.addRow(new Object[]{
                item.getId(),
                item.getFechaRecepcion() != null ? item.getFechaRecepcion().toString() : "",
                item.getOrdenCompra() != null ? item.getOrdenCompra().toString() : "",
                item.getBodega() != null ? item.getBodega().toString() : "",
                item.getTrabajador() != null ? item.getTrabajador().toString() : ""
            });
        }
    }

    private void cargarSeleccion() {
        int fila = tblDatos.getSelectedRow();
        if (fila >= 0 && fila < database.database.recepcionesCompra.size()) {
            Zapatos.RecepcionCompra item = database.database.recepcionesCompra.get(fila);
            txtId.setText(String.valueOf(item.getId()));
            txtFechaRecepcion.setText(item.getFechaRecepcion() != null ? item.getFechaRecepcion().toString() : "");
            cmbOrdenCompra.setSelectedItem(item.getOrdenCompra());
            cmbBodega.setSelectedItem(item.getBodega());
            cmbTrabajador.setSelectedItem(item.getTrabajador());
        }
    }

    private Zapatos.RecepcionCompra construirDesdeFormulario(Zapatos.RecepcionCompra entidad) {
        LocalDate valFechaRecepcion;
        try {
            valFechaRecepcion = LocalDate.parse(txtFechaRecepcion.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "El campo Fecha Recepción (YYYY-MM-DD) debe tener formato YYYY-MM-DD (ejemplo: 2025-10-15).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.OrdenCompra valOrdenCompra = (Zapatos.OrdenCompra) cmbOrdenCompra.getSelectedItem();
        if (valOrdenCompra == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Orden Compra (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Bodega valBodega = (Zapatos.Bodega) cmbBodega.getSelectedItem();
        if (valBodega == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Bodega (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Trabajador valTrabajador = (Zapatos.Trabajador) cmbTrabajador.getSelectedItem();
        if (valTrabajador == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Trabajador (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        entidad.setFechaRecepcion(valFechaRecepcion);
        entidad.setOrdenCompra(valOrdenCompra);
        entidad.setBodega(valBodega);
        entidad.setTrabajador(valTrabajador);
        return entidad;
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtFechaRecepcion.setText("");
        if (cmbOrdenCompra.getItemCount() > 0) cmbOrdenCompra.setSelectedIndex(0);
        if (cmbBodega.getItemCount() > 0) cmbBodega.setSelectedIndex(0);
        if (cmbTrabajador.getItemCount() > 0) cmbTrabajador.setSelectedIndex(0);
        tblDatos.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        pnlCentral = new javax.swing.JPanel();
        pnlFormulario = new javax.swing.JPanel();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblFechaRecepcion = new javax.swing.JLabel();
        txtFechaRecepcion = new javax.swing.JTextField();
        lblOrdenCompra = new javax.swing.JLabel();
        cmbOrdenCompra = new javax.swing.JComboBox<>();
        lblBodega = new javax.swing.JLabel();
        cmbBodega = new javax.swing.JComboBox<>();
        lblTrabajador = new javax.swing.JLabel();
        cmbTrabajador = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Recepción de Compras");
        setPreferredSize(new java.awt.Dimension(920, 620));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Recepción de Compras");
        pnlHeader.add(lblTitulo, java.awt.BorderLayout.WEST);

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlCentral.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 16, 12, 16));
        pnlCentral.setLayout(new java.awt.BorderLayout(10, 12));

        pnlFormulario.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Registro"));
        pnlFormulario.setLayout(new java.awt.GridLayout(5, 2, 10, 8));

        lblId.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblId.setText("ID:");
        pnlFormulario.add(lblId);
        txtId.setEditable(false);
        pnlFormulario.add(txtId);
        lblFechaRecepcion.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblFechaRecepcion.setText("Fecha Recepción (YYYY-MM-DD):");
        pnlFormulario.add(lblFechaRecepcion);
        pnlFormulario.add(txtFechaRecepcion);
        lblOrdenCompra.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblOrdenCompra.setText("Orden Compra:");
        pnlFormulario.add(lblOrdenCompra);
        pnlFormulario.add(cmbOrdenCompra);
        lblBodega.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblBodega.setText("Bodega:");
        pnlFormulario.add(lblBodega);
        pnlFormulario.add(cmbBodega);
        lblTrabajador.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblTrabajador.setText("Trabajador:");
        pnlFormulario.add(lblTrabajador);
        pnlFormulario.add(cmbTrabajador);

        pnlCentral.add(pnlFormulario, java.awt.BorderLayout.NORTH);

        tblDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {}
        ));
        jScrollPane1.setViewportView(tblDatos);

        pnlCentral.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pnlBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 12, 8));

        btnGuardar.setBackground(new java.awt.Color(22, 101, 52));
        btnGuardar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);
        pnlBotones.add(btnGuardar);

        btnActualizar.setBackground(new java.awt.Color(44, 82, 130));
        btnActualizar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnActualizar.setForeground(new java.awt.Color(255, 255, 255));
        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);
        pnlBotones.add(btnActualizar);

        btnEliminar.setBackground(new java.awt.Color(153, 27, 27));
        btnEliminar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);
        pnlBotones.add(btnEliminar);

        btnLimpiar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);
        pnlBotones.add(btnLimpiar);

        btnVolver.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnVolver.setText("Cerrar");
        btnVolver.addActionListener(this::btnVolverActionPerformed);
        pnlBotones.add(btnVolver);

        pnlCentral.add(pnlBotones, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlCentral, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        Zapatos.RecepcionCompra nuevo = construirDesdeFormulario(new Zapatos.RecepcionCompra());
        if (nuevo == null) {
            return;
        }
        nuevo.setId(database.database.siguienteId(database.database.recepcionesCompra));
        database.database.recepcionesCompra.add(nuevo);
        cargarTabla();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this, "Registro guardado correctamente.");
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        int fila = tblDatos.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro de la tabla para actualizar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Zapatos.RecepcionCompra actual = database.database.recepcionesCompra.get(fila);
        if (construirDesdeFormulario(actual) == null) {
            return;
        }
        cargarTabla();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this, "Registro actualizado correctamente.");
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        int fila = tblDatos.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro de la tabla para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int resp = JOptionPane.showConfirmDialog(this, "¿Desea eliminar el registro seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (resp == JOptionPane.YES_OPTION) {
            Zapatos.RecepcionCompra actual = database.database.recepcionesCompra.remove(fila);
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this, "Registro eliminado.");
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new RecepcionCompra().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlCentral;
    private javax.swing.JPanel pnlFormulario;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JTable tblDatos;
    private javax.swing.JLabel lblId;
    private javax.swing.JTextField txtId;
    private javax.swing.JLabel lblFechaRecepcion;
    private javax.swing.JTextField txtFechaRecepcion;
    private javax.swing.JLabel lblOrdenCompra;
    private javax.swing.JComboBox<Object> cmbOrdenCompra;
    private javax.swing.JLabel lblBodega;
    private javax.swing.JComboBox<Object> cmbBodega;
    private javax.swing.JLabel lblTrabajador;
    private javax.swing.JComboBox<Object> cmbTrabajador;
    // End of variables declaration//GEN-END:variables
}
