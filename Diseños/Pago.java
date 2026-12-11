package Diseños;

import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Pago extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Pago.class.getName());
    private DefaultTableModel modeloTabla;

    public Pago() {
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
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Fecha (YYYY-MM-DD)", "Monto", "Referencia", "Factura", "Método de Pago"}, 0) {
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
        Object selFactura = cmbFactura.getSelectedItem();
        cmbFactura.removeAllItems();
        for (Object item : database.database.facturas) {
            cmbFactura.addItem(item);
        }
        if (selFactura != null) {
            cmbFactura.setSelectedItem(selFactura);
        }
        Object selMetodoPago = cmbMetodoPago.getSelectedItem();
        cmbMetodoPago.removeAllItems();
        for (Object item : database.database.metodosPago) {
            cmbMetodoPago.addItem(item);
        }
        if (selMetodoPago != null) {
            cmbMetodoPago.setSelectedItem(selMetodoPago);
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Zapatos.Pago item : database.database.pagos) {
            modeloTabla.addRow(new Object[]{
                item.getId(),
                item.getFecha() != null ? item.getFecha().toString() : "",
                item.getMonto(),
                item.getReferencia(),
                item.getFactura() != null ? item.getFactura().toString() : "",
                item.getMetodoPago() != null ? item.getMetodoPago().toString() : ""
            });
        }
    }

    private void cargarSeleccion() {
        int fila = tblDatos.getSelectedRow();
        if (fila >= 0 && fila < database.database.pagos.size()) {
            Zapatos.Pago item = database.database.pagos.get(fila);
            txtId.setText(String.valueOf(item.getId()));
            txtFecha.setText(item.getFecha() != null ? item.getFecha().toString() : "");
            txtMonto.setText(String.valueOf(item.getMonto()));
            txtReferencia.setText(item.getReferencia() != null ? item.getReferencia() : "");
            cmbFactura.setSelectedItem(item.getFactura());
            cmbMetodoPago.setSelectedItem(item.getMetodoPago());
        }
    }

    private Zapatos.Pago construirDesdeFormulario(Zapatos.Pago entidad) {
        LocalDate valFecha;
        try {
            valFecha = LocalDate.parse(txtFecha.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "El campo Fecha (YYYY-MM-DD) debe tener formato YYYY-MM-DD (ejemplo: 2025-10-15).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        double valMonto;
        try {
            valMonto = Double.parseDouble(txtMonto.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Monto debe ser un número decimal válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        String valReferencia = txtReferencia.getText().trim();
        if (valReferencia.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El campo Referencia es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Factura valFactura = (Zapatos.Factura) cmbFactura.getSelectedItem();
        if (valFactura == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Factura (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.MetodoPago valMetodoPago = (Zapatos.MetodoPago) cmbMetodoPago.getSelectedItem();
        if (valMetodoPago == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Método de Pago (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        entidad.setFecha(valFecha);
        entidad.setMonto(valMonto);
        entidad.setReferencia(valReferencia);
        entidad.setFactura(valFactura);
        entidad.setMetodoPago(valMetodoPago);
        return entidad;
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtFecha.setText("");
        txtMonto.setText("");
        txtReferencia.setText("");
        if (cmbFactura.getItemCount() > 0) cmbFactura.setSelectedIndex(0);
        if (cmbMetodoPago.getItemCount() > 0) cmbMetodoPago.setSelectedIndex(0);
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
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        lblMonto = new javax.swing.JLabel();
        txtMonto = new javax.swing.JTextField();
        lblReferencia = new javax.swing.JLabel();
        txtReferencia = new javax.swing.JTextField();
        lblFactura = new javax.swing.JLabel();
        cmbFactura = new javax.swing.JComboBox<>();
        lblMetodoPago = new javax.swing.JLabel();
        cmbMetodoPago = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de Pagos");
        setPreferredSize(new java.awt.Dimension(920, 620));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Gestión de Pagos");
        pnlHeader.add(lblTitulo, java.awt.BorderLayout.WEST);

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlCentral.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 16, 12, 16));
        pnlCentral.setLayout(new java.awt.BorderLayout(10, 12));

        pnlFormulario.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Registro"));
        pnlFormulario.setLayout(new java.awt.GridLayout(3, 4, 10, 8));

        lblId.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblId.setText("ID:");
        pnlFormulario.add(lblId);
        txtId.setEditable(false);
        pnlFormulario.add(txtId);
        lblFecha.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblFecha.setText("Fecha (YYYY-MM-DD):");
        pnlFormulario.add(lblFecha);
        pnlFormulario.add(txtFecha);
        lblMonto.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblMonto.setText("Monto:");
        pnlFormulario.add(lblMonto);
        pnlFormulario.add(txtMonto);
        lblReferencia.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblReferencia.setText("Referencia:");
        pnlFormulario.add(lblReferencia);
        pnlFormulario.add(txtReferencia);
        lblFactura.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblFactura.setText("Factura:");
        pnlFormulario.add(lblFactura);
        pnlFormulario.add(cmbFactura);
        lblMetodoPago.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblMetodoPago.setText("Método de Pago:");
        pnlFormulario.add(lblMetodoPago);
        pnlFormulario.add(cmbMetodoPago);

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
        Zapatos.Pago nuevo = construirDesdeFormulario(new Zapatos.Pago());
        if (nuevo == null) {
            return;
        }
        nuevo.setId(database.database.siguienteId(database.database.pagos));
        database.database.pagos.add(nuevo);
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
        Zapatos.Pago actual = database.database.pagos.get(fila);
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
            Zapatos.Pago actual = database.database.pagos.remove(fila);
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
        java.awt.EventQueue.invokeLater(() -> new Pago().setVisible(true));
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
    private javax.swing.JLabel lblFecha;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JLabel lblMonto;
    private javax.swing.JTextField txtMonto;
    private javax.swing.JLabel lblReferencia;
    private javax.swing.JTextField txtReferencia;
    private javax.swing.JLabel lblFactura;
    private javax.swing.JComboBox<Object> cmbFactura;
    private javax.swing.JLabel lblMetodoPago;
    private javax.swing.JComboBox<Object> cmbMetodoPago;
    // End of variables declaration//GEN-END:variables
}
