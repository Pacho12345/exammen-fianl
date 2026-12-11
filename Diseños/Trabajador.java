package Diseños;

import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Trabajador extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Trabajador.class.getName());
    private DefaultTableModel modeloTabla;

    public Trabajador() {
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
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre", "Apellido", "N° Documento", "Dirección", "Teléfono", "Correo", "Tipo Documento", "Área Empresa", "Nivel Educativo", "Sexo", "Cargo", "Turno"}, 0) {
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
        Object selTipoDocumento = cmbTipoDocumento.getSelectedItem();
        cmbTipoDocumento.removeAllItems();
        for (Object item : database.database.tiposDocumento) {
            cmbTipoDocumento.addItem(item);
        }
        if (selTipoDocumento != null) {
            cmbTipoDocumento.setSelectedItem(selTipoDocumento);
        }
        Object selAreaEmpresa = cmbAreaEmpresa.getSelectedItem();
        cmbAreaEmpresa.removeAllItems();
        for (Object item : database.database.areasEmpresa) {
            cmbAreaEmpresa.addItem(item);
        }
        if (selAreaEmpresa != null) {
            cmbAreaEmpresa.setSelectedItem(selAreaEmpresa);
        }
        Object selNivelEducativo = cmbNivelEducativo.getSelectedItem();
        cmbNivelEducativo.removeAllItems();
        for (Object item : database.database.nivelesEducativos) {
            cmbNivelEducativo.addItem(item);
        }
        if (selNivelEducativo != null) {
            cmbNivelEducativo.setSelectedItem(selNivelEducativo);
        }
        Object selSexo = cmbSexo.getSelectedItem();
        cmbSexo.removeAllItems();
        for (Object item : database.database.sexos) {
            cmbSexo.addItem(item);
        }
        if (selSexo != null) {
            cmbSexo.setSelectedItem(selSexo);
        }
        Object selCargo = cmbCargo.getSelectedItem();
        cmbCargo.removeAllItems();
        for (Object item : database.database.cargos) {
            cmbCargo.addItem(item);
        }
        if (selCargo != null) {
            cmbCargo.setSelectedItem(selCargo);
        }
        Object selTurno = cmbTurno.getSelectedItem();
        cmbTurno.removeAllItems();
        for (Object item : database.database.turnos) {
            cmbTurno.addItem(item);
        }
        if (selTurno != null) {
            cmbTurno.setSelectedItem(selTurno);
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Zapatos.Trabajador item : database.database.trabajadores) {
            modeloTabla.addRow(new Object[]{
                item.getId(),
                item.getNombre(),
                item.getApellido(),
                item.getNumeroDocumento(),
                item.getDireccion(),
                item.getTelefono(),
                item.getCorreo(),
                item.getTipoDocumento() != null ? item.getTipoDocumento().toString() : "",
                item.getAreaEmpresa() != null ? item.getAreaEmpresa().toString() : "",
                item.getNivelEducativo() != null ? item.getNivelEducativo().toString() : "",
                item.getSexo() != null ? item.getSexo().toString() : "",
                item.getCargo() != null ? item.getCargo().toString() : "",
                item.getTurno() != null ? item.getTurno().toString() : ""
            });
        }
    }

    private void cargarSeleccion() {
        int fila = tblDatos.getSelectedRow();
        if (fila >= 0 && fila < database.database.trabajadores.size()) {
            Zapatos.Trabajador item = database.database.trabajadores.get(fila);
            txtId.setText(String.valueOf(item.getId()));
            txtNombre.setText(item.getNombre() != null ? item.getNombre() : "");
            txtApellido.setText(item.getApellido() != null ? item.getApellido() : "");
            txtNumeroDocumento.setText(String.valueOf(item.getNumeroDocumento()));
            txtDireccion.setText(item.getDireccion() != null ? item.getDireccion() : "");
            txtTelefono.setText(String.valueOf(item.getTelefono()));
            txtCorreo.setText(item.getCorreo() != null ? item.getCorreo() : "");
            cmbTipoDocumento.setSelectedItem(item.getTipoDocumento());
            cmbAreaEmpresa.setSelectedItem(item.getAreaEmpresa());
            cmbNivelEducativo.setSelectedItem(item.getNivelEducativo());
            cmbSexo.setSelectedItem(item.getSexo());
            cmbCargo.setSelectedItem(item.getCargo());
            cmbTurno.setSelectedItem(item.getTurno());
        }
    }

    private Zapatos.Trabajador construirDesdeFormulario(Zapatos.Trabajador entidad) {
        String valNombre = txtNombre.getText().trim();
        if (valNombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El campo Nombre es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        String valApellido = txtApellido.getText().trim();
        if (valApellido.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El campo Apellido es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        long valNumeroDocumento;
        try {
            valNumeroDocumento = Long.parseLong(txtNumeroDocumento.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo N° Documento debe ser un número entero válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        String valDireccion = txtDireccion.getText().trim();
        if (valDireccion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El campo Dirección es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        long valTelefono;
        try {
            valTelefono = Long.parseLong(txtTelefono.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Teléfono debe ser un número entero válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        String valCorreo = txtCorreo.getText().trim();
        if (valCorreo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El campo Correo es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.TipoDocumento valTipoDocumento = (Zapatos.TipoDocumento) cmbTipoDocumento.getSelectedItem();
        if (valTipoDocumento == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Tipo Documento (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.AreaEmpresa valAreaEmpresa = (Zapatos.AreaEmpresa) cmbAreaEmpresa.getSelectedItem();
        if (valAreaEmpresa == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Área Empresa (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.NivelEducativo valNivelEducativo = (Zapatos.NivelEducativo) cmbNivelEducativo.getSelectedItem();
        if (valNivelEducativo == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Nivel Educativo (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Sexo valSexo = (Zapatos.Sexo) cmbSexo.getSelectedItem();
        if (valSexo == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Sexo (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Cargo valCargo = (Zapatos.Cargo) cmbCargo.getSelectedItem();
        if (valCargo == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Cargo (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.Turno valTurno = (Zapatos.Turno) cmbTurno.getSelectedItem();
        if (valTurno == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Turno (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        entidad.setNombre(valNombre);
        entidad.setApellido(valApellido);
        entidad.setNumeroDocumento(valNumeroDocumento);
        entidad.setDireccion(valDireccion);
        entidad.setTelefono(valTelefono);
        entidad.setCorreo(valCorreo);
        entidad.setTipoDocumento(valTipoDocumento);
        entidad.setAreaEmpresa(valAreaEmpresa);
        entidad.setNivelEducativo(valNivelEducativo);
        entidad.setSexo(valSexo);
        entidad.setCargo(valCargo);
        entidad.setTurno(valTurno);
        return entidad;
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtNumeroDocumento.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        if (cmbTipoDocumento.getItemCount() > 0) cmbTipoDocumento.setSelectedIndex(0);
        if (cmbAreaEmpresa.getItemCount() > 0) cmbAreaEmpresa.setSelectedIndex(0);
        if (cmbNivelEducativo.getItemCount() > 0) cmbNivelEducativo.setSelectedIndex(0);
        if (cmbSexo.getItemCount() > 0) cmbSexo.setSelectedIndex(0);
        if (cmbCargo.getItemCount() > 0) cmbCargo.setSelectedIndex(0);
        if (cmbTurno.getItemCount() > 0) cmbTurno.setSelectedIndex(0);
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
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblApellido = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        lblNumeroDocumento = new javax.swing.JLabel();
        txtNumeroDocumento = new javax.swing.JTextField();
        lblDireccion = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblTipoDocumento = new javax.swing.JLabel();
        cmbTipoDocumento = new javax.swing.JComboBox<>();
        lblAreaEmpresa = new javax.swing.JLabel();
        cmbAreaEmpresa = new javax.swing.JComboBox<>();
        lblNivelEducativo = new javax.swing.JLabel();
        cmbNivelEducativo = new javax.swing.JComboBox<>();
        lblSexo = new javax.swing.JLabel();
        cmbSexo = new javax.swing.JComboBox<>();
        lblCargo = new javax.swing.JLabel();
        cmbCargo = new javax.swing.JComboBox<>();
        lblTurno = new javax.swing.JLabel();
        cmbTurno = new javax.swing.JComboBox<>();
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
        setTitle("Gestión de Trabajadores");
        setPreferredSize(new java.awt.Dimension(920, 620));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Gestión de Trabajadores");
        pnlHeader.add(lblTitulo, java.awt.BorderLayout.WEST);

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlCentral.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 16, 12, 16));
        pnlCentral.setLayout(new java.awt.BorderLayout(10, 12));

        pnlFormulario.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Registro"));
        pnlFormulario.setLayout(new java.awt.GridLayout(7, 4, 10, 8));

        lblId.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblId.setText("ID:");
        pnlFormulario.add(lblId);
        txtId.setEditable(false);
        pnlFormulario.add(txtId);
        lblNombre.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblNombre.setText("Nombre:");
        pnlFormulario.add(lblNombre);
        pnlFormulario.add(txtNombre);
        lblApellido.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblApellido.setText("Apellido:");
        pnlFormulario.add(lblApellido);
        pnlFormulario.add(txtApellido);
        lblNumeroDocumento.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblNumeroDocumento.setText("N° Documento:");
        pnlFormulario.add(lblNumeroDocumento);
        pnlFormulario.add(txtNumeroDocumento);
        lblDireccion.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblDireccion.setText("Dirección:");
        pnlFormulario.add(lblDireccion);
        pnlFormulario.add(txtDireccion);
        lblTelefono.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblTelefono.setText("Teléfono:");
        pnlFormulario.add(lblTelefono);
        pnlFormulario.add(txtTelefono);
        lblCorreo.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblCorreo.setText("Correo:");
        pnlFormulario.add(lblCorreo);
        pnlFormulario.add(txtCorreo);
        lblTipoDocumento.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblTipoDocumento.setText("Tipo Documento:");
        pnlFormulario.add(lblTipoDocumento);
        pnlFormulario.add(cmbTipoDocumento);
        lblAreaEmpresa.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblAreaEmpresa.setText("Área Empresa:");
        pnlFormulario.add(lblAreaEmpresa);
        pnlFormulario.add(cmbAreaEmpresa);
        lblNivelEducativo.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblNivelEducativo.setText("Nivel Educativo:");
        pnlFormulario.add(lblNivelEducativo);
        pnlFormulario.add(cmbNivelEducativo);
        lblSexo.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblSexo.setText("Sexo:");
        pnlFormulario.add(lblSexo);
        pnlFormulario.add(cmbSexo);
        lblCargo.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblCargo.setText("Cargo:");
        pnlFormulario.add(lblCargo);
        pnlFormulario.add(cmbCargo);
        lblTurno.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblTurno.setText("Turno:");
        pnlFormulario.add(lblTurno);
        pnlFormulario.add(cmbTurno);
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
        Zapatos.Trabajador nuevo = construirDesdeFormulario(new Zapatos.Trabajador());
        if (nuevo == null) {
            return;
        }
        nuevo.setId(database.database.siguienteId(database.database.trabajadores));
        database.database.trabajadores.add(nuevo);
        database.database.personas.add(nuevo);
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
        Zapatos.Trabajador actual = database.database.trabajadores.get(fila);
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
            Zapatos.Trabajador actual = database.database.trabajadores.remove(fila);
            database.database.personas.remove(actual);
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
        java.awt.EventQueue.invokeLater(() -> new Trabajador().setVisible(true));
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
    private javax.swing.JLabel lblNombre;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JLabel lblApellido;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JLabel lblNumeroDocumento;
    private javax.swing.JTextField txtNumeroDocumento;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JLabel lblTipoDocumento;
    private javax.swing.JComboBox<Object> cmbTipoDocumento;
    private javax.swing.JLabel lblAreaEmpresa;
    private javax.swing.JComboBox<Object> cmbAreaEmpresa;
    private javax.swing.JLabel lblNivelEducativo;
    private javax.swing.JComboBox<Object> cmbNivelEducativo;
    private javax.swing.JLabel lblSexo;
    private javax.swing.JComboBox<Object> cmbSexo;
    private javax.swing.JLabel lblCargo;
    private javax.swing.JComboBox<Object> cmbCargo;
    private javax.swing.JLabel lblTurno;
    private javax.swing.JComboBox<Object> cmbTurno;
    private javax.swing.JLabel lblEspacio1;
    private javax.swing.JLabel lblEspacio2;
    // End of variables declaration//GEN-END:variables
}
