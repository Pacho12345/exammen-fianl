package Diseños;

import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Contrato extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Contrato.class.getName());
    private DefaultTableModel modeloTabla;

    public Contrato() {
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
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Fecha Inicio (YYYY-MM-DD)", "Fecha Fin (YYYY-MM-DD)", "Salario Pactado", "Trabajador", "Tipo Contrato"}, 0) {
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
        Object selTrabajador = cmbTrabajador.getSelectedItem();
        cmbTrabajador.removeAllItems();
        for (Object item : database.database.trabajadores) {
            cmbTrabajador.addItem(item);
        }
        if (selTrabajador != null) {
            cmbTrabajador.setSelectedItem(selTrabajador);
        }
        Object selTipoContrato = cmbTipoContrato.getSelectedItem();
        cmbTipoContrato.removeAllItems();
        for (Object item : database.database.tiposContrato) {
            cmbTipoContrato.addItem(item);
        }
        if (selTipoContrato != null) {
            cmbTipoContrato.setSelectedItem(selTipoContrato);
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Zapatos.Contrato item : database.database.contratos) {
            modeloTabla.addRow(new Object[]{
                item.getId(),
                item.getFechaInicio() != null ? item.getFechaInicio().toString() : "",
                item.getFechaFin() != null ? item.getFechaFin().toString() : "",
                item.getSalarioPactado(),
                item.getTrabajador() != null ? item.getTrabajador().toString() : "",
                item.getTipoContrato() != null ? item.getTipoContrato().toString() : ""
            });
        }
    }

    private void cargarSeleccion() {
        int fila = tblDatos.getSelectedRow();
        if (fila >= 0 && fila < database.database.contratos.size()) {
            Zapatos.Contrato item = database.database.contratos.get(fila);
            txtId.setText(String.valueOf(item.getId()));
            txtFechaInicio.setText(item.getFechaInicio() != null ? item.getFechaInicio().toString() : "");
            txtFechaFin.setText(item.getFechaFin() != null ? item.getFechaFin().toString() : "");
            txtSalarioPactado.setText(String.valueOf(item.getSalarioPactado()));
            cmbTrabajador.setSelectedItem(item.getTrabajador());
            cmbTipoContrato.setSelectedItem(item.getTipoContrato());
        }
    }

    private Zapatos.Contrato construirDesdeFormulario(Zapatos.Contrato entidad) {
        LocalDate valFechaInicio;
        try {
            valFechaInicio = LocalDate.parse(txtFechaInicio.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "El campo Fecha Inicio (YYYY-MM-DD) debe tener formato YYYY-MM-DD (ejemplo: 2025-10-15).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        LocalDate valFechaFin;
        try {
            valFechaFin = LocalDate.parse(txtFechaFin.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "El campo Fecha Fin (YYYY-MM-DD) debe tener formato YYYY-MM-DD (ejemplo: 2025-10-15).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        double valSalarioPactado;
        try {
            valSalarioPactado = Double.parseDouble(txtSalarioPactado.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Salario Pactado debe ser un número decimal válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Trabajador valTrabajador = (Zapatos.Trabajador) cmbTrabajador.getSelectedItem();
        if (valTrabajador == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Trabajador (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.TipoContrato valTipoContrato = (Zapatos.TipoContrato) cmbTipoContrato.getSelectedItem();
        if (valTipoContrato == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Tipo Contrato (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        entidad.setFechaInicio(valFechaInicio);
        entidad.setFechaFin(valFechaFin);
        entidad.setSalarioPactado(valSalarioPactado);
        entidad.setTrabajador(valTrabajador);
        entidad.setTipoContrato(valTipoContrato);
        return entidad;
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtFechaInicio.setText("");
        txtFechaFin.setText("");
        txtSalarioPactado.setText("");
        if (cmbTrabajador.getItemCount() > 0) cmbTrabajador.setSelectedIndex(0);
        if (cmbTipoContrato.getItemCount() > 0) cmbTipoContrato.setSelectedIndex(0);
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
        lblFechaFin = new javax.swing.JLabel();
        txtFechaFin = new javax.swing.JTextField();
        lblSalarioPactado = new javax.swing.JLabel();
        txtSalarioPactado = new javax.swing.JTextField();
        lblTrabajador = new javax.swing.JLabel();
        cmbTrabajador = new javax.swing.JComboBox<>();
        lblTipoContrato = new javax.swing.JLabel();
        cmbTipoContrato = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de Contratos");
        setPreferredSize(new java.awt.Dimension(920, 620));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Gestión de Contratos");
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
        lblFechaInicio.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblFechaInicio.setText("Fecha Inicio (YYYY-MM-DD):");
        pnlFormulario.add(lblFechaInicio);
        pnlFormulario.add(txtFechaInicio);
        lblFechaFin.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblFechaFin.setText("Fecha Fin (YYYY-MM-DD):");
        pnlFormulario.add(lblFechaFin);
        pnlFormulario.add(txtFechaFin);
        lblSalarioPactado.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblSalarioPactado.setText("Salario Pactado:");
        pnlFormulario.add(lblSalarioPactado);
        pnlFormulario.add(txtSalarioPactado);
        lblTrabajador.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblTrabajador.setText("Trabajador:");
        pnlFormulario.add(lblTrabajador);
        pnlFormulario.add(cmbTrabajador);
        lblTipoContrato.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblTipoContrato.setText("Tipo Contrato:");
        pnlFormulario.add(lblTipoContrato);
        pnlFormulario.add(cmbTipoContrato);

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
        Zapatos.Contrato nuevo = construirDesdeFormulario(new Zapatos.Contrato());
        if (nuevo == null) {
            return;
        }
        nuevo.setId(database.database.siguienteId(database.database.contratos));
        database.database.contratos.add(nuevo);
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
        Zapatos.Contrato actual = database.database.contratos.get(fila);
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
            Zapatos.Contrato actual = database.database.contratos.remove(fila);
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
        java.awt.EventQueue.invokeLater(() -> new Contrato().setVisible(true));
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
    private javax.swing.JLabel lblFechaFin;
    private javax.swing.JTextField txtFechaFin;
    private javax.swing.JLabel lblSalarioPactado;
    private javax.swing.JTextField txtSalarioPactado;
    private javax.swing.JLabel lblTrabajador;
    private javax.swing.JComboBox<Object> cmbTrabajador;
    private javax.swing.JLabel lblTipoContrato;
    private javax.swing.JComboBox<Object> cmbTipoContrato;
    // End of variables declaration//GEN-END:variables
}
