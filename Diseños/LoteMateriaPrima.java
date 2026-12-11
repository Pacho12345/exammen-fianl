package Diseños;

import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class LoteMateriaPrima extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LoteMateriaPrima.class.getName());
    private DefaultTableModel modeloTabla;

    public LoteMateriaPrima() {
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
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Código Lote", "Fecha Ingreso (YYYY-MM-DD)", "Cantidad", "Proveedor", "Bodega", "Materia Prima"}, 0) {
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
        Object selProveedor = cmbProveedor.getSelectedItem();
        cmbProveedor.removeAllItems();
        for (Object item : database.database.proveedores) {
            cmbProveedor.addItem(item);
        }
        if (selProveedor != null) {
            cmbProveedor.setSelectedItem(selProveedor);
        }
        Object selBodega = cmbBodega.getSelectedItem();
        cmbBodega.removeAllItems();
        for (Object item : database.database.bodegas) {
            cmbBodega.addItem(item);
        }
        if (selBodega != null) {
            cmbBodega.setSelectedItem(selBodega);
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
        for (Zapatos.LoteMateriaPrima item : database.database.lotesMateriaPrima) {
            modeloTabla.addRow(new Object[]{
                item.getId(),
                item.getCodigoLote(),
                item.getFechaIngreso() != null ? item.getFechaIngreso().toString() : "",
                item.getCantidad(),
                item.getProveedor() != null ? item.getProveedor().toString() : "",
                item.getBodega() != null ? item.getBodega().toString() : "",
                item.getMateriaPrima() != null ? item.getMateriaPrima().toString() : ""
            });
        }
    }

    private void cargarSeleccion() {
        int fila = tblDatos.getSelectedRow();
        if (fila >= 0 && fila < database.database.lotesMateriaPrima.size()) {
            Zapatos.LoteMateriaPrima item = database.database.lotesMateriaPrima.get(fila);
            txtId.setText(String.valueOf(item.getId()));
            txtCodigoLote.setText(String.valueOf(item.getCodigoLote()));
            txtFechaIngreso.setText(item.getFechaIngreso() != null ? item.getFechaIngreso().toString() : "");
            txtCantidad.setText(String.valueOf(item.getCantidad()));
            cmbProveedor.setSelectedItem(item.getProveedor());
            cmbBodega.setSelectedItem(item.getBodega());
            cmbMateriaPrima.setSelectedItem(item.getMateriaPrima());
        }
    }

    private Zapatos.LoteMateriaPrima construirDesdeFormulario(Zapatos.LoteMateriaPrima entidad) {
        long valCodigoLote;
        try {
            valCodigoLote = Long.parseLong(txtCodigoLote.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Código Lote debe ser un número entero válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        LocalDate valFechaIngreso;
        try {
            valFechaIngreso = LocalDate.parse(txtFechaIngreso.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "El campo Fecha Ingreso (YYYY-MM-DD) debe tener formato YYYY-MM-DD (ejemplo: 2025-10-15).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        double valCantidad;
        try {
            valCantidad = Double.parseDouble(txtCantidad.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Cantidad debe ser un número decimal válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Proveedor valProveedor = (Zapatos.Proveedor) cmbProveedor.getSelectedItem();
        if (valProveedor == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Proveedor (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Bodega valBodega = (Zapatos.Bodega) cmbBodega.getSelectedItem();
        if (valBodega == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Bodega (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.MateriaPrima valMateriaPrima = (Zapatos.MateriaPrima) cmbMateriaPrima.getSelectedItem();
        if (valMateriaPrima == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Materia Prima (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        entidad.setCodigoLote(valCodigoLote);
        entidad.setFechaIngreso(valFechaIngreso);
        entidad.setCantidad(valCantidad);
        entidad.setProveedor(valProveedor);
        entidad.setBodega(valBodega);
        entidad.setMateriaPrima(valMateriaPrima);
        return entidad;
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtCodigoLote.setText("");
        txtFechaIngreso.setText("");
        txtCantidad.setText("");
        if (cmbProveedor.getItemCount() > 0) cmbProveedor.setSelectedIndex(0);
        if (cmbBodega.getItemCount() > 0) cmbBodega.setSelectedIndex(0);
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
        lblCodigoLote = new javax.swing.JLabel();
        txtCodigoLote = new javax.swing.JTextField();
        lblFechaIngreso = new javax.swing.JLabel();
        txtFechaIngreso = new javax.swing.JTextField();
        lblCantidad = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        lblProveedor = new javax.swing.JLabel();
        cmbProveedor = new javax.swing.JComboBox<>();
        lblBodega = new javax.swing.JLabel();
        cmbBodega = new javax.swing.JComboBox<>();
        lblMateriaPrima = new javax.swing.JLabel();
        cmbMateriaPrima = new javax.swing.JComboBox<>();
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
        setTitle("Lotes de Materia Prima");
        setPreferredSize(new java.awt.Dimension(920, 620));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Lotes de Materia Prima");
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
        lblCodigoLote.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblCodigoLote.setText("Código Lote:");
        pnlFormulario.add(lblCodigoLote);
        pnlFormulario.add(txtCodigoLote);
        lblFechaIngreso.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblFechaIngreso.setText("Fecha Ingreso (YYYY-MM-DD):");
        pnlFormulario.add(lblFechaIngreso);
        pnlFormulario.add(txtFechaIngreso);
        lblCantidad.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblCantidad.setText("Cantidad:");
        pnlFormulario.add(lblCantidad);
        pnlFormulario.add(txtCantidad);
        lblProveedor.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblProveedor.setText("Proveedor:");
        pnlFormulario.add(lblProveedor);
        pnlFormulario.add(cmbProveedor);
        lblBodega.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblBodega.setText("Bodega:");
        pnlFormulario.add(lblBodega);
        pnlFormulario.add(cmbBodega);
        lblMateriaPrima.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblMateriaPrima.setText("Materia Prima:");
        pnlFormulario.add(lblMateriaPrima);
        pnlFormulario.add(cmbMateriaPrima);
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
        Zapatos.LoteMateriaPrima nuevo = construirDesdeFormulario(new Zapatos.LoteMateriaPrima());
        if (nuevo == null) {
            return;
        }
        nuevo.setId(database.database.siguienteId(database.database.lotesMateriaPrima));
        database.database.lotesMateriaPrima.add(nuevo);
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
        Zapatos.LoteMateriaPrima actual = database.database.lotesMateriaPrima.get(fila);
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
            Zapatos.LoteMateriaPrima actual = database.database.lotesMateriaPrima.remove(fila);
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
        java.awt.EventQueue.invokeLater(() -> new LoteMateriaPrima().setVisible(true));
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
    private javax.swing.JLabel lblCodigoLote;
    private javax.swing.JTextField txtCodigoLote;
    private javax.swing.JLabel lblFechaIngreso;
    private javax.swing.JTextField txtFechaIngreso;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JLabel lblProveedor;
    private javax.swing.JComboBox<Object> cmbProveedor;
    private javax.swing.JLabel lblBodega;
    private javax.swing.JComboBox<Object> cmbBodega;
    private javax.swing.JLabel lblMateriaPrima;
    private javax.swing.JComboBox<Object> cmbMateriaPrima;
    private javax.swing.JLabel lblEspacio1;
    private javax.swing.JLabel lblEspacio2;
    // End of variables declaration//GEN-END:variables
}
