package Diseños;

import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Detallepedido extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Detallepedido.class.getName());
    private DefaultTableModel modeloTabla;

    public Detallepedido() {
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
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Cantidad", "Precio Unitario", "Pedido", "Variante Zapato"}, 0) {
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
        Object selPedido = cmbPedido.getSelectedItem();
        cmbPedido.removeAllItems();
        for (Object item : database.database.pedidos) {
            cmbPedido.addItem(item);
        }
        if (selPedido != null) {
            cmbPedido.setSelectedItem(selPedido);
        }
        Object selVarianteZapato = cmbVarianteZapato.getSelectedItem();
        cmbVarianteZapato.removeAllItems();
        for (Object item : database.database.variantesZapato) {
            cmbVarianteZapato.addItem(item);
        }
        if (selVarianteZapato != null) {
            cmbVarianteZapato.setSelectedItem(selVarianteZapato);
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Zapatos.DetallePedido item : database.database.detallesPedido) {
            modeloTabla.addRow(new Object[]{
                item.getId(),
                item.getCantidad(),
                item.getPrecioUnitario(),
                item.getPedido() != null ? item.getPedido().toString() : "",
                item.getVarianteZapato() != null ? item.getVarianteZapato().toString() : ""
            });
        }
    }

    private void cargarSeleccion() {
        int fila = tblDatos.getSelectedRow();
        if (fila >= 0 && fila < database.database.detallesPedido.size()) {
            Zapatos.DetallePedido item = database.database.detallesPedido.get(fila);
            txtId.setText(String.valueOf(item.getId()));
            txtCantidad.setText(String.valueOf(item.getCantidad()));
            txtPrecioUnitario.setText(String.valueOf(item.getPrecioUnitario()));
            cmbPedido.setSelectedItem(item.getPedido());
            cmbVarianteZapato.setSelectedItem(item.getVarianteZapato());
        }
    }

    private Zapatos.DetallePedido construirDesdeFormulario(Zapatos.DetallePedido entidad) {
        int valCantidad;
        try {
            valCantidad = Integer.parseInt(txtCantidad.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Cantidad debe ser un número entero válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        double valPrecioUnitario;
        try {
            valPrecioUnitario = Double.parseDouble(txtPrecioUnitario.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Precio Unitario debe ser un número decimal válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Pedido valPedido = (Zapatos.Pedido) cmbPedido.getSelectedItem();
        if (valPedido == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Pedido (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.VarianteZapato valVarianteZapato = (Zapatos.VarianteZapato) cmbVarianteZapato.getSelectedItem();
        if (valVarianteZapato == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Variante Zapato (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        entidad.setCantidad(valCantidad);
        entidad.setPrecioUnitario(valPrecioUnitario);
        entidad.setPedido(valPedido);
        entidad.setVarianteZapato(valVarianteZapato);
        return entidad;
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtCantidad.setText("");
        txtPrecioUnitario.setText("");
        if (cmbPedido.getItemCount() > 0) cmbPedido.setSelectedIndex(0);
        if (cmbVarianteZapato.getItemCount() > 0) cmbVarianteZapato.setSelectedIndex(0);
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
        lblCantidad = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        lblPrecioUnitario = new javax.swing.JLabel();
        txtPrecioUnitario = new javax.swing.JTextField();
        lblPedido = new javax.swing.JLabel();
        cmbPedido = new javax.swing.JComboBox<>();
        lblVarianteZapato = new javax.swing.JLabel();
        cmbVarianteZapato = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Detalle de Pedido");
        setPreferredSize(new java.awt.Dimension(920, 620));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Detalle de Pedido");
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
        lblCantidad.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblCantidad.setText("Cantidad:");
        pnlFormulario.add(lblCantidad);
        pnlFormulario.add(txtCantidad);
        lblPrecioUnitario.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblPrecioUnitario.setText("Precio Unitario:");
        pnlFormulario.add(lblPrecioUnitario);
        pnlFormulario.add(txtPrecioUnitario);
        lblPedido.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblPedido.setText("Pedido:");
        pnlFormulario.add(lblPedido);
        pnlFormulario.add(cmbPedido);
        lblVarianteZapato.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblVarianteZapato.setText("Variante Zapato:");
        pnlFormulario.add(lblVarianteZapato);
        pnlFormulario.add(cmbVarianteZapato);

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
        Zapatos.DetallePedido nuevo = construirDesdeFormulario(new Zapatos.DetallePedido());
        if (nuevo == null) {
            return;
        }
        nuevo.setId(database.database.siguienteId(database.database.detallesPedido));
        database.database.detallesPedido.add(nuevo);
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
        Zapatos.DetallePedido actual = database.database.detallesPedido.get(fila);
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
            Zapatos.DetallePedido actual = database.database.detallesPedido.remove(fila);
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
        java.awt.EventQueue.invokeLater(() -> new Detallepedido().setVisible(true));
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
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JLabel lblPrecioUnitario;
    private javax.swing.JTextField txtPrecioUnitario;
    private javax.swing.JLabel lblPedido;
    private javax.swing.JComboBox<Object> cmbPedido;
    private javax.swing.JLabel lblVarianteZapato;
    private javax.swing.JComboBox<Object> cmbVarianteZapato;
    // End of variables declaration//GEN-END:variables
}
