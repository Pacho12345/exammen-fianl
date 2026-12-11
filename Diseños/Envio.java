package Diseños;

import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Envio extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Envio.class.getName());
    private DefaultTableModel modeloTabla;

    public Envio() {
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
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Número de Guía", "Fecha Envío (YYYY-MM-DD)", "Fecha Entrega (YYYY-MM-DD)", "Estado", "Pedido", "Vehículo", "Dirección Envío"}, 0) {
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
        Object selVehiculo = cmbVehiculo.getSelectedItem();
        cmbVehiculo.removeAllItems();
        for (Object item : database.database.vehiculos) {
            cmbVehiculo.addItem(item);
        }
        if (selVehiculo != null) {
            cmbVehiculo.setSelectedItem(selVehiculo);
        }
        Object selDireccionEnvio = cmbDireccionEnvio.getSelectedItem();
        cmbDireccionEnvio.removeAllItems();
        for (Object item : database.database.direccionesEnvio) {
            cmbDireccionEnvio.addItem(item);
        }
        if (selDireccionEnvio != null) {
            cmbDireccionEnvio.setSelectedItem(selDireccionEnvio);
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Zapatos.Envio item : database.database.envios) {
            modeloTabla.addRow(new Object[]{
                item.getId(),
                item.getNumeroGuia(),
                item.getFechaEnvio() != null ? item.getFechaEnvio().toString() : "",
                item.getFechaEntrega() != null ? item.getFechaEntrega().toString() : "",
                item.getEstado(),
                item.getPedido() != null ? item.getPedido().toString() : "",
                item.getVehiculo() != null ? item.getVehiculo().toString() : "",
                item.getDireccionEnvio() != null ? item.getDireccionEnvio().toString() : ""
            });
        }
    }

    private void cargarSeleccion() {
        int fila = tblDatos.getSelectedRow();
        if (fila >= 0 && fila < database.database.envios.size()) {
            Zapatos.Envio item = database.database.envios.get(fila);
            txtId.setText(String.valueOf(item.getId()));
            txtNumeroGuia.setText(String.valueOf(item.getNumeroGuia()));
            txtFechaEnvio.setText(item.getFechaEnvio() != null ? item.getFechaEnvio().toString() : "");
            txtFechaEntrega.setText(item.getFechaEntrega() != null ? item.getFechaEntrega().toString() : "");
            txtEstado.setText(item.getEstado() != null ? item.getEstado() : "");
            cmbPedido.setSelectedItem(item.getPedido());
            cmbVehiculo.setSelectedItem(item.getVehiculo());
            cmbDireccionEnvio.setSelectedItem(item.getDireccionEnvio());
        }
    }

    private Zapatos.Envio construirDesdeFormulario(Zapatos.Envio entidad) {
        long valNumeroGuia;
        try {
            valNumeroGuia = Long.parseLong(txtNumeroGuia.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Número de Guía debe ser un número entero válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        LocalDate valFechaEnvio;
        try {
            valFechaEnvio = LocalDate.parse(txtFechaEnvio.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "El campo Fecha Envío (YYYY-MM-DD) debe tener formato YYYY-MM-DD (ejemplo: 2025-10-15).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        LocalDate valFechaEntrega;
        try {
            valFechaEntrega = LocalDate.parse(txtFechaEntrega.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "El campo Fecha Entrega (YYYY-MM-DD) debe tener formato YYYY-MM-DD (ejemplo: 2025-10-15).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        String valEstado = txtEstado.getText().trim();
        if (valEstado.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El campo Estado es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Pedido valPedido = (Zapatos.Pedido) cmbPedido.getSelectedItem();
        if (valPedido == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Pedido (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Vehiculo valVehiculo = (Zapatos.Vehiculo) cmbVehiculo.getSelectedItem();
        if (valVehiculo == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Vehículo (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.DireccionEnvio valDireccionEnvio = (Zapatos.DireccionEnvio) cmbDireccionEnvio.getSelectedItem();
        if (valDireccionEnvio == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Dirección Envío (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        entidad.setNumeroGuia(valNumeroGuia);
        entidad.setFechaEnvio(valFechaEnvio);
        entidad.setFechaEntrega(valFechaEntrega);
        entidad.setEstado(valEstado);
        entidad.setPedido(valPedido);
        entidad.setVehiculo(valVehiculo);
        entidad.setDireccionEnvio(valDireccionEnvio);
        return entidad;
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtNumeroGuia.setText("");
        txtFechaEnvio.setText("");
        txtFechaEntrega.setText("");
        txtEstado.setText("");
        if (cmbPedido.getItemCount() > 0) cmbPedido.setSelectedIndex(0);
        if (cmbVehiculo.getItemCount() > 0) cmbVehiculo.setSelectedIndex(0);
        if (cmbDireccionEnvio.getItemCount() > 0) cmbDireccionEnvio.setSelectedIndex(0);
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
        lblNumeroGuia = new javax.swing.JLabel();
        txtNumeroGuia = new javax.swing.JTextField();
        lblFechaEnvio = new javax.swing.JLabel();
        txtFechaEnvio = new javax.swing.JTextField();
        lblFechaEntrega = new javax.swing.JLabel();
        txtFechaEntrega = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        txtEstado = new javax.swing.JTextField();
        lblPedido = new javax.swing.JLabel();
        cmbPedido = new javax.swing.JComboBox<>();
        lblVehiculo = new javax.swing.JLabel();
        cmbVehiculo = new javax.swing.JComboBox<>();
        lblDireccionEnvio = new javax.swing.JLabel();
        cmbDireccionEnvio = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de Envíos");
        setPreferredSize(new java.awt.Dimension(920, 620));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Gestión de Envíos");
        pnlHeader.add(lblTitulo, java.awt.BorderLayout.WEST);

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlCentral.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 16, 12, 16));
        pnlCentral.setLayout(new java.awt.BorderLayout(10, 12));

        pnlFormulario.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Registro"));
        pnlFormulario.setLayout(new java.awt.GridLayout(4, 4, 10, 8));

        lblId.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblId.setText("ID:");
        pnlFormulario.add(lblId);
        txtId.setEditable(false);
        pnlFormulario.add(txtId);
        lblNumeroGuia.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblNumeroGuia.setText("Número de Guía:");
        pnlFormulario.add(lblNumeroGuia);
        pnlFormulario.add(txtNumeroGuia);
        lblFechaEnvio.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblFechaEnvio.setText("Fecha Envío (YYYY-MM-DD):");
        pnlFormulario.add(lblFechaEnvio);
        pnlFormulario.add(txtFechaEnvio);
        lblFechaEntrega.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblFechaEntrega.setText("Fecha Entrega (YYYY-MM-DD):");
        pnlFormulario.add(lblFechaEntrega);
        pnlFormulario.add(txtFechaEntrega);
        lblEstado.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblEstado.setText("Estado:");
        pnlFormulario.add(lblEstado);
        pnlFormulario.add(txtEstado);
        lblPedido.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblPedido.setText("Pedido:");
        pnlFormulario.add(lblPedido);
        pnlFormulario.add(cmbPedido);
        lblVehiculo.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblVehiculo.setText("Vehículo:");
        pnlFormulario.add(lblVehiculo);
        pnlFormulario.add(cmbVehiculo);
        lblDireccionEnvio.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblDireccionEnvio.setText("Dirección Envío:");
        pnlFormulario.add(lblDireccionEnvio);
        pnlFormulario.add(cmbDireccionEnvio);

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
        Zapatos.Envio nuevo = construirDesdeFormulario(new Zapatos.Envio());
        if (nuevo == null) {
            return;
        }
        nuevo.setId(database.database.siguienteId(database.database.envios));
        database.database.envios.add(nuevo);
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
        Zapatos.Envio actual = database.database.envios.get(fila);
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
            Zapatos.Envio actual = database.database.envios.remove(fila);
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
        java.awt.EventQueue.invokeLater(() -> new Envio().setVisible(true));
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
    private javax.swing.JLabel lblNumeroGuia;
    private javax.swing.JTextField txtNumeroGuia;
    private javax.swing.JLabel lblFechaEnvio;
    private javax.swing.JTextField txtFechaEnvio;
    private javax.swing.JLabel lblFechaEntrega;
    private javax.swing.JTextField txtFechaEntrega;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JTextField txtEstado;
    private javax.swing.JLabel lblPedido;
    private javax.swing.JComboBox<Object> cmbPedido;
    private javax.swing.JLabel lblVehiculo;
    private javax.swing.JComboBox<Object> cmbVehiculo;
    private javax.swing.JLabel lblDireccionEnvio;
    private javax.swing.JComboBox<Object> cmbDireccionEnvio;
    // End of variables declaration//GEN-END:variables
}
