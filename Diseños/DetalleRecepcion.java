package Diseños;

import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DetalleRecepcion extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DetalleRecepcion.class.getName());
    private DefaultTableModel modeloTabla;

    public DetalleRecepcion() {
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
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Cantidad Recibida", "Recepción Compra", "Lote Materia Prima", "Materia Prima"}, 0) {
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
        Object selRecepcionCompra = cmbRecepcionCompra.getSelectedItem();
        cmbRecepcionCompra.removeAllItems();
        for (Object item : database.database.recepcionesCompra) {
            cmbRecepcionCompra.addItem(item);
        }
        if (selRecepcionCompra != null) {
            cmbRecepcionCompra.setSelectedItem(selRecepcionCompra);
        }
        Object selLoteMateriaPrima = cmbLoteMateriaPrima.getSelectedItem();
        cmbLoteMateriaPrima.removeAllItems();
        for (Object item : database.database.lotesMateriaPrima) {
            cmbLoteMateriaPrima.addItem(item);
        }
        if (selLoteMateriaPrima != null) {
            cmbLoteMateriaPrima.setSelectedItem(selLoteMateriaPrima);
        }
        Object selMateriaPrima = cmbMateriaPrima.getSelectedItem();
        cmbMateriaPrima.removeAllItems();
        for (Object item : database.database.materiasPrimas) {
            cmbMateriaPrima.addItem(item);
        }
        if (selMateriaPrima != null) {
            cmbMateriaPrima.setSelectedItem(selMateriaPrima);
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Zapatos.DetalleRecepcion item : database.database.detallesRecepcion) {
            modeloTabla.addRow(new Object[]{
                item.getId(),
                item.getCantidadRecibida(),
                item.getRecepcionCompra() != null ? item.getRecepcionCompra().toString() : "",
                item.getLoteMateriaPrima() != null ? item.getLoteMateriaPrima().toString() : "",
                item.getMateriaPrima() != null ? item.getMateriaPrima().toString() : ""
            });
        }
    }

    private void cargarSeleccion() {
        int fila = tblDatos.getSelectedRow();
        if (fila >= 0 && fila < database.database.detallesRecepcion.size()) {
            Zapatos.DetalleRecepcion item = database.database.detallesRecepcion.get(fila);
            txtId.setText(String.valueOf(item.getId()));
            txtCantidadRecibida.setText(String.valueOf(item.getCantidadRecibida()));
            cmbRecepcionCompra.setSelectedItem(item.getRecepcionCompra());
            cmbLoteMateriaPrima.setSelectedItem(item.getLoteMateriaPrima());
            cmbMateriaPrima.setSelectedItem(item.getMateriaPrima());
        }
    }

    private Zapatos.DetalleRecepcion construirDesdeFormulario(Zapatos.DetalleRecepcion entidad) {
        double valCantidadRecibida;
        try {
            valCantidadRecibida = Double.parseDouble(txtCantidadRecibida.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Cantidad Recibida debe ser un número decimal válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.RecepcionCompra valRecepcionCompra = (Zapatos.RecepcionCompra) cmbRecepcionCompra.getSelectedItem();
        if (valRecepcionCompra == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Recepción Compra (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.LoteMateriaPrima valLoteMateriaPrima = (Zapatos.LoteMateriaPrima) cmbLoteMateriaPrima.getSelectedItem();
        if (valLoteMateriaPrima == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Lote Materia Prima (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.MateriaPrima valMateriaPrima = (Zapatos.MateriaPrima) cmbMateriaPrima.getSelectedItem();
        if (valMateriaPrima == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Materia Prima (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        entidad.setCantidadRecibida(valCantidadRecibida);
        entidad.setRecepcionCompra(valRecepcionCompra);
        entidad.setLoteMateriaPrima(valLoteMateriaPrima);
        entidad.setMateriaPrima(valMateriaPrima);
        return entidad;
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtCantidadRecibida.setText("");
        if (cmbRecepcionCompra.getItemCount() > 0) cmbRecepcionCompra.setSelectedIndex(0);
        if (cmbLoteMateriaPrima.getItemCount() > 0) cmbLoteMateriaPrima.setSelectedIndex(0);
        if (cmbMateriaPrima.getItemCount() > 0) cmbMateriaPrima.setSelectedIndex(0);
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
        lblCantidadRecibida = new javax.swing.JLabel();
        txtCantidadRecibida = new javax.swing.JTextField();
        lblRecepcionCompra = new javax.swing.JLabel();
        cmbRecepcionCompra = new javax.swing.JComboBox<>();
        lblLoteMateriaPrima = new javax.swing.JLabel();
        cmbLoteMateriaPrima = new javax.swing.JComboBox<>();
        lblMateriaPrima = new javax.swing.JLabel();
        cmbMateriaPrima = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Detalle de Recepción");
        setPreferredSize(new java.awt.Dimension(920, 620));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Detalle de Recepción");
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
        lblCantidadRecibida.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblCantidadRecibida.setText("Cantidad Recibida:");
        pnlFormulario.add(lblCantidadRecibida);
        pnlFormulario.add(txtCantidadRecibida);
        lblRecepcionCompra.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblRecepcionCompra.setText("Recepción Compra:");
        pnlFormulario.add(lblRecepcionCompra);
        pnlFormulario.add(cmbRecepcionCompra);
        lblLoteMateriaPrima.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblLoteMateriaPrima.setText("Lote Materia Prima:");
        pnlFormulario.add(lblLoteMateriaPrima);
        pnlFormulario.add(cmbLoteMateriaPrima);
        lblMateriaPrima.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblMateriaPrima.setText("Materia Prima:");
        pnlFormulario.add(lblMateriaPrima);
        pnlFormulario.add(cmbMateriaPrima);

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
        Zapatos.DetalleRecepcion nuevo = construirDesdeFormulario(new Zapatos.DetalleRecepcion());
        if (nuevo == null) {
            return;
        }
        nuevo.setId(database.database.siguienteId(database.database.detallesRecepcion));
        database.database.detallesRecepcion.add(nuevo);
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
        Zapatos.DetalleRecepcion actual = database.database.detallesRecepcion.get(fila);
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
            Zapatos.DetalleRecepcion actual = database.database.detallesRecepcion.remove(fila);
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
        java.awt.EventQueue.invokeLater(() -> new DetalleRecepcion().setVisible(true));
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
    private javax.swing.JLabel lblCantidadRecibida;
    private javax.swing.JTextField txtCantidadRecibida;
    private javax.swing.JLabel lblRecepcionCompra;
    private javax.swing.JComboBox<Object> cmbRecepcionCompra;
    private javax.swing.JLabel lblLoteMateriaPrima;
    private javax.swing.JComboBox<Object> cmbLoteMateriaPrima;
    private javax.swing.JLabel lblMateriaPrima;
    private javax.swing.JComboBox<Object> cmbMateriaPrima;
    // End of variables declaration//GEN-END:variables
}
