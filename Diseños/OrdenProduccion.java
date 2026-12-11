package Diseños;

import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class OrdenProduccion extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(OrdenProduccion.class.getName());
    private DefaultTableModel modeloTabla;

    public OrdenProduccion() {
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
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Fecha Inicio (YYYY-MM-DD)", "Fecha Est. Entrega (YYYY-MM-DD)", "Cantidad a Fabricar", "Variante Zapato", "Trabajador", "Estado Producción", "Pedido"}, 0) {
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
        Object selVarianteZapato = cmbVarianteZapato.getSelectedItem();
        cmbVarianteZapato.removeAllItems();
        for (Object item : database.database.variantesZapato) {
            cmbVarianteZapato.addItem(item);
        }
        if (selVarianteZapato != null) {
            cmbVarianteZapato.setSelectedItem(selVarianteZapato);
        }
        Object selTrabajador = cmbTrabajador.getSelectedItem();
        cmbTrabajador.removeAllItems();
        for (Object item : database.database.trabajadores) {
            cmbTrabajador.addItem(item);
        }
        if (selTrabajador != null) {
            cmbTrabajador.setSelectedItem(selTrabajador);
        }
        Object selEstadoProduccion = cmbEstadoProduccion.getSelectedItem();
        cmbEstadoProduccion.removeAllItems();
        for (Object item : database.database.estadosProduccion) {
            cmbEstadoProduccion.addItem(item);
        }
        if (selEstadoProduccion != null) {
            cmbEstadoProduccion.setSelectedItem(selEstadoProduccion);
        }
        Object selPedido = cmbPedido.getSelectedItem();
        cmbPedido.removeAllItems();
        for (Object item : database.database.pedidos) {
            cmbPedido.addItem(item);
        }
        if (selPedido != null) {
            cmbPedido.setSelectedItem(selPedido);
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Zapatos.OrdenProduccion item : database.database.ordenesProduccion) {
            modeloTabla.addRow(new Object[]{
                item.getId(),
                item.getFechaInicio() != null ? item.getFechaInicio().toString() : "",
                item.getFechaEstimadaEntrega() != null ? item.getFechaEstimadaEntrega().toString() : "",
                item.getCantidadFabricar(),
                item.getVarianteZapato() != null ? item.getVarianteZapato().toString() : "",
                item.getTrabajador() != null ? item.getTrabajador().toString() : "",
                item.getEstadoProduccion() != null ? item.getEstadoProduccion().toString() : "",
                item.getPedido() != null ? item.getPedido().toString() : ""
            });
        }
    }

    private void cargarSeleccion() {
        int fila = tblDatos.getSelectedRow();
        if (fila >= 0 && fila < database.database.ordenesProduccion.size()) {
            Zapatos.OrdenProduccion item = database.database.ordenesProduccion.get(fila);
            txtId.setText(String.valueOf(item.getId()));
            txtFechaInicio.setText(item.getFechaInicio() != null ? item.getFechaInicio().toString() : "");
            txtFechaEstimadaEntrega.setText(item.getFechaEstimadaEntrega() != null ? item.getFechaEstimadaEntrega().toString() : "");
            txtCantidadFabricar.setText(String.valueOf(item.getCantidadFabricar()));
            cmbVarianteZapato.setSelectedItem(item.getVarianteZapato());
            cmbTrabajador.setSelectedItem(item.getTrabajador());
            cmbEstadoProduccion.setSelectedItem(item.getEstadoProduccion());
            cmbPedido.setSelectedItem(item.getPedido());
        }
    }

    private Zapatos.OrdenProduccion construirDesdeFormulario(Zapatos.OrdenProduccion entidad) {
        LocalDate valFechaInicio;
        try {
            valFechaInicio = LocalDate.parse(txtFechaInicio.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "El campo Fecha Inicio (YYYY-MM-DD) debe tener formato YYYY-MM-DD (ejemplo: 2025-10-15).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        LocalDate valFechaEstimadaEntrega;
        try {
            valFechaEstimadaEntrega = LocalDate.parse(txtFechaEstimadaEntrega.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "El campo Fecha Est. Entrega (YYYY-MM-DD) debe tener formato YYYY-MM-DD (ejemplo: 2025-10-15).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        int valCantidadFabricar;
        try {
            valCantidadFabricar = Integer.parseInt(txtCantidadFabricar.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Cantidad a Fabricar debe ser un número entero válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.VarianteZapato valVarianteZapato = (Zapatos.VarianteZapato) cmbVarianteZapato.getSelectedItem();
        if (valVarianteZapato == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Variante Zapato (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Trabajador valTrabajador = (Zapatos.Trabajador) cmbTrabajador.getSelectedItem();
        if (valTrabajador == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Trabajador (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.EstadoProduccion valEstadoProduccion = (Zapatos.EstadoProduccion) cmbEstadoProduccion.getSelectedItem();
        if (valEstadoProduccion == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Estado Producción (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Pedido valPedido = (Zapatos.Pedido) cmbPedido.getSelectedItem();
        if (valPedido == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Pedido (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        entidad.setFechaInicio(valFechaInicio);
        entidad.setFechaEstimadaEntrega(valFechaEstimadaEntrega);
        entidad.setCantidadFabricar(valCantidadFabricar);
        entidad.setVarianteZapato(valVarianteZapato);
        entidad.setTrabajador(valTrabajador);
        entidad.setEstadoProduccion(valEstadoProduccion);
        entidad.setPedido(valPedido);
        return entidad;
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtFechaInicio.setText("");
        txtFechaEstimadaEntrega.setText("");
        txtCantidadFabricar.setText("");
        if (cmbVarianteZapato.getItemCount() > 0) cmbVarianteZapato.setSelectedIndex(0);
        if (cmbTrabajador.getItemCount() > 0) cmbTrabajador.setSelectedIndex(0);
        if (cmbEstadoProduccion.getItemCount() > 0) cmbEstadoProduccion.setSelectedIndex(0);
        if (cmbPedido.getItemCount() > 0) cmbPedido.setSelectedIndex(0);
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
        lblFechaInicio = new javax.swing.JLabel();
        txtFechaInicio = new javax.swing.JTextField();
        lblFechaEstimadaEntrega = new javax.swing.JLabel();
        txtFechaEstimadaEntrega = new javax.swing.JTextField();
        lblCantidadFabricar = new javax.swing.JLabel();
        txtCantidadFabricar = new javax.swing.JTextField();
        lblVarianteZapato = new javax.swing.JLabel();
        cmbVarianteZapato = new javax.swing.JComboBox<>();
        lblTrabajador = new javax.swing.JLabel();
        cmbTrabajador = new javax.swing.JComboBox<>();
        lblEstadoProduccion = new javax.swing.JLabel();
        cmbEstadoProduccion = new javax.swing.JComboBox<>();
        lblPedido = new javax.swing.JLabel();
        cmbPedido = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Órdenes de Producción");
        setPreferredSize(new java.awt.Dimension(920, 620));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Órdenes de Producción");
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
        lblFechaInicio.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblFechaInicio.setText("Fecha Inicio (YYYY-MM-DD):");
        pnlFormulario.add(lblFechaInicio);
        pnlFormulario.add(txtFechaInicio);
        lblFechaEstimadaEntrega.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblFechaEstimadaEntrega.setText("Fecha Est. Entrega (YYYY-MM-DD):");
        pnlFormulario.add(lblFechaEstimadaEntrega);
        pnlFormulario.add(txtFechaEstimadaEntrega);
        lblCantidadFabricar.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblCantidadFabricar.setText("Cantidad a Fabricar:");
        pnlFormulario.add(lblCantidadFabricar);
        pnlFormulario.add(txtCantidadFabricar);
        lblVarianteZapato.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblVarianteZapato.setText("Variante Zapato:");
        pnlFormulario.add(lblVarianteZapato);
        pnlFormulario.add(cmbVarianteZapato);
        lblTrabajador.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblTrabajador.setText("Trabajador:");
        pnlFormulario.add(lblTrabajador);
        pnlFormulario.add(cmbTrabajador);
        lblEstadoProduccion.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblEstadoProduccion.setText("Estado Producción:");
        pnlFormulario.add(lblEstadoProduccion);
        pnlFormulario.add(cmbEstadoProduccion);
        lblPedido.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblPedido.setText("Pedido:");
        pnlFormulario.add(lblPedido);
        pnlFormulario.add(cmbPedido);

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
        Zapatos.OrdenProduccion nuevo = construirDesdeFormulario(new Zapatos.OrdenProduccion());
        if (nuevo == null) {
            return;
        }
        nuevo.setId(database.database.siguienteId(database.database.ordenesProduccion));
        database.database.ordenesProduccion.add(nuevo);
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
        Zapatos.OrdenProduccion actual = database.database.ordenesProduccion.get(fila);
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
            Zapatos.OrdenProduccion actual = database.database.ordenesProduccion.remove(fila);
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
        java.awt.EventQueue.invokeLater(() -> new OrdenProduccion().setVisible(true));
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
    private javax.swing.JLabel lblFechaInicio;
    private javax.swing.JTextField txtFechaInicio;
    private javax.swing.JLabel lblFechaEstimadaEntrega;
    private javax.swing.JTextField txtFechaEstimadaEntrega;
    private javax.swing.JLabel lblCantidadFabricar;
    private javax.swing.JTextField txtCantidadFabricar;
    private javax.swing.JLabel lblVarianteZapato;
    private javax.swing.JComboBox<Object> cmbVarianteZapato;
    private javax.swing.JLabel lblTrabajador;
    private javax.swing.JComboBox<Object> cmbTrabajador;
    private javax.swing.JLabel lblEstadoProduccion;
    private javax.swing.JComboBox<Object> cmbEstadoProduccion;
    private javax.swing.JLabel lblPedido;
    private javax.swing.JComboBox<Object> cmbPedido;
    // End of variables declaration//GEN-END:variables
}
