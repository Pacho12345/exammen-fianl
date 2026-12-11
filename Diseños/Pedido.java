package Diseños;

import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Pedido extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Pedido.class.getName());
    private DefaultTableModel modeloTabla;

    public Pedido() {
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
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Fecha (YYYY-MM-DD)", "Valor Estimado", "Cliente", "Dirección Envío", "Estado Pedido", "Trabajador"}, 0) {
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
        Object selCliente = cmbCliente.getSelectedItem();
        cmbCliente.removeAllItems();
        for (Object item : database.database.clientes) {
            cmbCliente.addItem(item);
        }
        if (selCliente != null) {
            cmbCliente.setSelectedItem(selCliente);
        }
        Object selDireccionEnvio = cmbDireccionEnvio.getSelectedItem();
        cmbDireccionEnvio.removeAllItems();
        for (Object item : database.database.direccionesEnvio) {
            cmbDireccionEnvio.addItem(item);
        }
        if (selDireccionEnvio != null) {
            cmbDireccionEnvio.setSelectedItem(selDireccionEnvio);
        }
        Object selEstadoPedido = cmbEstadoPedido.getSelectedItem();
        cmbEstadoPedido.removeAllItems();
        for (Object item : database.database.estadosPedido) {
            cmbEstadoPedido.addItem(item);
        }
        if (selEstadoPedido != null) {
            cmbEstadoPedido.setSelectedItem(selEstadoPedido);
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
        for (Zapatos.Pedido item : database.database.pedidos) {
            modeloTabla.addRow(new Object[]{
                item.getId(),
                item.getFecha() != null ? item.getFecha().toString() : "",
                item.getValorEstimado(),
                item.getCliente() != null ? item.getCliente().toString() : "",
                item.getDireccionEnvio() != null ? item.getDireccionEnvio().toString() : "",
                item.getEstadoPedido() != null ? item.getEstadoPedido().toString() : "",
                item.getTrabajador() != null ? item.getTrabajador().toString() : ""
            });
        }
    }

    private void cargarSeleccion() {
        int fila = tblDatos.getSelectedRow();
        if (fila >= 0 && fila < database.database.pedidos.size()) {
            Zapatos.Pedido item = database.database.pedidos.get(fila);
            txtId.setText(String.valueOf(item.getId()));
            txtFecha.setText(item.getFecha() != null ? item.getFecha().toString() : "");
            txtValorEstimado.setText(String.valueOf(item.getValorEstimado()));
            cmbCliente.setSelectedItem(item.getCliente());
            cmbDireccionEnvio.setSelectedItem(item.getDireccionEnvio());
            cmbEstadoPedido.setSelectedItem(item.getEstadoPedido());
            cmbTrabajador.setSelectedItem(item.getTrabajador());
        }
    }

    private Zapatos.Pedido construirDesdeFormulario(Zapatos.Pedido entidad) {
        LocalDate valFecha;
        try {
            valFecha = LocalDate.parse(txtFecha.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "El campo Fecha (YYYY-MM-DD) debe tener formato YYYY-MM-DD (ejemplo: 2025-10-15).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        double valValorEstimado;
        try {
            valValorEstimado = Double.parseDouble(txtValorEstimado.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Valor Estimado debe ser un número decimal válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Cliente valCliente = (Zapatos.Cliente) cmbCliente.getSelectedItem();
        if (valCliente == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Cliente (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.DireccionEnvio valDireccionEnvio = (Zapatos.DireccionEnvio) cmbDireccionEnvio.getSelectedItem();
        if (valDireccionEnvio == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Dirección Envío (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.EstadoPedido valEstadoPedido = (Zapatos.EstadoPedido) cmbEstadoPedido.getSelectedItem();
        if (valEstadoPedido == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Estado Pedido (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Trabajador valTrabajador = (Zapatos.Trabajador) cmbTrabajador.getSelectedItem();
        if (valTrabajador == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Trabajador (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        entidad.setFecha(valFecha);
        entidad.setValorEstimado(valValorEstimado);
        entidad.setCliente(valCliente);
        entidad.setDireccionEnvio(valDireccionEnvio);
        entidad.setEstadoPedido(valEstadoPedido);
        entidad.setTrabajador(valTrabajador);
        return entidad;
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtFecha.setText("");
        txtValorEstimado.setText("");
        if (cmbCliente.getItemCount() > 0) cmbCliente.setSelectedIndex(0);
        if (cmbDireccionEnvio.getItemCount() > 0) cmbDireccionEnvio.setSelectedIndex(0);
        if (cmbEstadoPedido.getItemCount() > 0) cmbEstadoPedido.setSelectedIndex(0);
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
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        lblValorEstimado = new javax.swing.JLabel();
        txtValorEstimado = new javax.swing.JTextField();
        lblCliente = new javax.swing.JLabel();
        cmbCliente = new javax.swing.JComboBox<>();
        lblDireccionEnvio = new javax.swing.JLabel();
        cmbDireccionEnvio = new javax.swing.JComboBox<>();
        lblEstadoPedido = new javax.swing.JLabel();
        cmbEstadoPedido = new javax.swing.JComboBox<>();
        lblTrabajador = new javax.swing.JLabel();
        cmbTrabajador = new javax.swing.JComboBox<>();
        lblEspacio1 = new javax.swing.JLabel();
        lblEspacio2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de Pedidos");
        setPreferredSize(new java.awt.Dimension(920, 620));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Gestión de Pedidos");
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
        lblFecha.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblFecha.setText("Fecha (YYYY-MM-DD):");
        pnlFormulario.add(lblFecha);
        pnlFormulario.add(txtFecha);
        lblValorEstimado.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblValorEstimado.setText("Valor Estimado:");
        pnlFormulario.add(lblValorEstimado);
        pnlFormulario.add(txtValorEstimado);
        lblCliente.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblCliente.setText("Cliente:");
        pnlFormulario.add(lblCliente);
        pnlFormulario.add(cmbCliente);
        lblDireccionEnvio.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblDireccionEnvio.setText("Dirección Envío:");
        pnlFormulario.add(lblDireccionEnvio);
        pnlFormulario.add(cmbDireccionEnvio);
        lblEstadoPedido.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblEstadoPedido.setText("Estado Pedido:");
        pnlFormulario.add(lblEstadoPedido);
        pnlFormulario.add(cmbEstadoPedido);
        lblTrabajador.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblTrabajador.setText("Trabajador:");
        pnlFormulario.add(lblTrabajador);
        pnlFormulario.add(cmbTrabajador);
        lblEspacio1.setText("");
        pnlFormulario.add(lblEspacio1);
        lblEspacio2.setText("");
        pnlFormulario.add(lblEspacio2);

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
        Zapatos.Pedido nuevo = construirDesdeFormulario(new Zapatos.Pedido());
        if (nuevo == null) {
            return;
        }
        nuevo.setId(database.database.siguienteId(database.database.pedidos));
        database.database.pedidos.add(nuevo);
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
        Zapatos.Pedido actual = database.database.pedidos.get(fila);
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
            Zapatos.Pedido actual = database.database.pedidos.remove(fila);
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
        java.awt.EventQueue.invokeLater(() -> new Pedido().setVisible(true));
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
    private javax.swing.JLabel lblValorEstimado;
    private javax.swing.JTextField txtValorEstimado;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JComboBox<Object> cmbCliente;
    private javax.swing.JLabel lblDireccionEnvio;
    private javax.swing.JComboBox<Object> cmbDireccionEnvio;
    private javax.swing.JLabel lblEstadoPedido;
    private javax.swing.JComboBox<Object> cmbEstadoPedido;
    private javax.swing.JLabel lblTrabajador;
    private javax.swing.JComboBox<Object> cmbTrabajador;
    private javax.swing.JLabel lblEspacio1;
    private javax.swing.JLabel lblEspacio2;
    // End of variables declaration//GEN-END:variables
}
