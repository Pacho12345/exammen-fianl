package Diseños;

import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DireccionEnvio extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DireccionEnvio.class.getName());
    private DefaultTableModel modeloTabla;

    public DireccionEnvio() {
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
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Dirección", "Ciudad", "Departamento", "Teléfono Contacto", "Cliente"}, 0) {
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
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Zapatos.DireccionEnvio item : database.database.direccionesEnvio) {
            modeloTabla.addRow(new Object[]{
                item.getId(),
                item.getDireccion(),
                item.getCiudad(),
                item.getDepartamento(),
                item.getContacto(),
                item.getCliente() != null ? item.getCliente().toString() : ""
            });
        }
    }

    private void cargarSeleccion() {
        int fila = tblDatos.getSelectedRow();
        if (fila >= 0 && fila < database.database.direccionesEnvio.size()) {
            Zapatos.DireccionEnvio item = database.database.direccionesEnvio.get(fila);
            txtId.setText(String.valueOf(item.getId()));
            txtDireccion.setText(item.getDireccion() != null ? item.getDireccion() : "");
            txtCiudad.setText(item.getCiudad() != null ? item.getCiudad() : "");
            txtDepartamento.setText(item.getDepartamento() != null ? item.getDepartamento() : "");
            txtContacto.setText(String.valueOf(item.getContacto()));
            cmbCliente.setSelectedItem(item.getCliente());
        }
    }

    private Zapatos.DireccionEnvio construirDesdeFormulario(Zapatos.DireccionEnvio entidad) {
        String valDireccion = txtDireccion.getText().trim();
        if (valDireccion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El campo Dirección es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        String valCiudad = txtCiudad.getText().trim();
        if (valCiudad.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El campo Ciudad es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        String valDepartamento = txtDepartamento.getText().trim();
        if (valDepartamento.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El campo Departamento es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        long valContacto;
        try {
            valContacto = Long.parseLong(txtContacto.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Teléfono Contacto debe ser un número entero válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Cliente valCliente = (Zapatos.Cliente) cmbCliente.getSelectedItem();
        if (valCliente == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Cliente (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        entidad.setDireccion(valDireccion);
        entidad.setCiudad(valCiudad);
        entidad.setDepartamento(valDepartamento);
        entidad.setContacto(valContacto);
        entidad.setCliente(valCliente);
        return entidad;
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtDireccion.setText("");
        txtCiudad.setText("");
        txtDepartamento.setText("");
        txtContacto.setText("");
        if (cmbCliente.getItemCount() > 0) cmbCliente.setSelectedIndex(0);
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
        lblDireccion = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        lblCiudad = new javax.swing.JLabel();
        txtCiudad = new javax.swing.JTextField();
        lblDepartamento = new javax.swing.JLabel();
        txtDepartamento = new javax.swing.JTextField();
        lblContacto = new javax.swing.JLabel();
        txtContacto = new javax.swing.JTextField();
        lblCliente = new javax.swing.JLabel();
        cmbCliente = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Direcciones de Envío");
        setPreferredSize(new java.awt.Dimension(920, 620));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Direcciones de Envío");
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
        lblDireccion.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblDireccion.setText("Dirección:");
        pnlFormulario.add(lblDireccion);
        pnlFormulario.add(txtDireccion);
        lblCiudad.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblCiudad.setText("Ciudad:");
        pnlFormulario.add(lblCiudad);
        pnlFormulario.add(txtCiudad);
        lblDepartamento.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblDepartamento.setText("Departamento:");
        pnlFormulario.add(lblDepartamento);
        pnlFormulario.add(txtDepartamento);
        lblContacto.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblContacto.setText("Teléfono Contacto:");
        pnlFormulario.add(lblContacto);
        pnlFormulario.add(txtContacto);
        lblCliente.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblCliente.setText("Cliente:");
        pnlFormulario.add(lblCliente);
        pnlFormulario.add(cmbCliente);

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
        Zapatos.DireccionEnvio nuevo = construirDesdeFormulario(new Zapatos.DireccionEnvio());
        if (nuevo == null) {
            return;
        }
        nuevo.setId(database.database.siguienteId(database.database.direccionesEnvio));
        database.database.direccionesEnvio.add(nuevo);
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
        Zapatos.DireccionEnvio actual = database.database.direccionesEnvio.get(fila);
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
            Zapatos.DireccionEnvio actual = database.database.direccionesEnvio.remove(fila);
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
        java.awt.EventQueue.invokeLater(() -> new DireccionEnvio().setVisible(true));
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
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JLabel lblCiudad;
    private javax.swing.JTextField txtCiudad;
    private javax.swing.JLabel lblDepartamento;
    private javax.swing.JTextField txtDepartamento;
    private javax.swing.JLabel lblContacto;
    private javax.swing.JTextField txtContacto;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JComboBox<Object> cmbCliente;
    // End of variables declaration//GEN-END:variables
}
