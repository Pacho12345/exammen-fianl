package Diseños;

import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VarianteZapato extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VarianteZapato.class.getName());
    private DefaultTableModel modeloTabla;

    public VarianteZapato() {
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
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Talla", "Color", "Precio Unitario", "Stock", "Modelo Zapato"}, 0) {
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
        Object selModeloZapato = cmbModeloZapato.getSelectedItem();
        cmbModeloZapato.removeAllItems();
        for (Object item : database.database.modelosZapato) {
            cmbModeloZapato.addItem(item);
        }
        if (selModeloZapato != null) {
            cmbModeloZapato.setSelectedItem(selModeloZapato);
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Zapatos.VarianteZapato item : database.database.variantesZapato) {
            modeloTabla.addRow(new Object[]{
                item.getId(),
                item.getTalla(),
                item.getColor(),
                item.getPrecioUnitario(),
                item.getStock(),
                item.getModeloZapato() != null ? item.getModeloZapato().toString() : ""
            });
        }
    }

    private void cargarSeleccion() {
        int fila = tblDatos.getSelectedRow();
        if (fila >= 0 && fila < database.database.variantesZapato.size()) {
            Zapatos.VarianteZapato item = database.database.variantesZapato.get(fila);
            txtId.setText(String.valueOf(item.getId()));
            txtTalla.setText(item.getTalla() != null ? item.getTalla() : "");
            txtColor.setText(item.getColor() != null ? item.getColor() : "");
            txtPrecioUnitario.setText(String.valueOf(item.getPrecioUnitario()));
            txtStock.setText(String.valueOf(item.getStock()));
            cmbModeloZapato.setSelectedItem(item.getModeloZapato());
        }
    }

    private Zapatos.VarianteZapato construirDesdeFormulario(Zapatos.VarianteZapato entidad) {
        String valTalla = txtTalla.getText().trim();
        if (valTalla.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El campo Talla es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        String valColor = txtColor.getText().trim();
        if (valColor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El campo Color es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        double valPrecioUnitario;
        try {
            valPrecioUnitario = Double.parseDouble(txtPrecioUnitario.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Precio Unitario debe ser un número decimal válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        int valStock;
        try {
            valStock = Integer.parseInt(txtStock.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El campo Stock debe ser un número entero válido.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Zapatos.ModeloZapato valModeloZapato = (Zapatos.ModeloZapato) cmbModeloZapato.getSelectedItem();
        if (valModeloZapato == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un valor para Modelo Zapato (registre primero uno si la lista está vacía).", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        entidad.setTalla(valTalla);
        entidad.setColor(valColor);
        entidad.setPrecioUnitario(valPrecioUnitario);
        entidad.setStock(valStock);
        entidad.setModeloZapato(valModeloZapato);
        return entidad;
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtTalla.setText("");
        txtColor.setText("");
        txtPrecioUnitario.setText("");
        txtStock.setText("");
        if (cmbModeloZapato.getItemCount() > 0) cmbModeloZapato.setSelectedIndex(0);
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
        lblTalla = new javax.swing.JLabel();
        txtTalla = new javax.swing.JTextField();
        lblColor = new javax.swing.JLabel();
        txtColor = new javax.swing.JTextField();
        lblPrecioUnitario = new javax.swing.JLabel();
        txtPrecioUnitario = new javax.swing.JTextField();
        lblStock = new javax.swing.JLabel();
        txtStock = new javax.swing.JTextField();
        lblModeloZapato = new javax.swing.JLabel();
        cmbModeloZapato = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Variantes de Zapato");
        setPreferredSize(new java.awt.Dimension(920, 620));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Variantes de Zapato");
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
        lblTalla.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblTalla.setText("Talla:");
        pnlFormulario.add(lblTalla);
        pnlFormulario.add(txtTalla);
        lblColor.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblColor.setText("Color:");
        pnlFormulario.add(lblColor);
        pnlFormulario.add(txtColor);
        lblPrecioUnitario.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblPrecioUnitario.setText("Precio Unitario:");
        pnlFormulario.add(lblPrecioUnitario);
        pnlFormulario.add(txtPrecioUnitario);
        lblStock.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblStock.setText("Stock:");
        pnlFormulario.add(lblStock);
        pnlFormulario.add(txtStock);
        lblModeloZapato.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblModeloZapato.setText("Modelo Zapato:");
        pnlFormulario.add(lblModeloZapato);
        pnlFormulario.add(cmbModeloZapato);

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
        Zapatos.VarianteZapato nuevo = construirDesdeFormulario(new Zapatos.VarianteZapato());
        if (nuevo == null) {
            return;
        }
        nuevo.setId(database.database.siguienteId(database.database.variantesZapato));
        database.database.variantesZapato.add(nuevo);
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
        Zapatos.VarianteZapato actual = database.database.variantesZapato.get(fila);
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
            Zapatos.VarianteZapato actual = database.database.variantesZapato.remove(fila);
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
        java.awt.EventQueue.invokeLater(() -> new VarianteZapato().setVisible(true));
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
    private javax.swing.JLabel lblTalla;
    private javax.swing.JTextField txtTalla;
    private javax.swing.JLabel lblColor;
    private javax.swing.JTextField txtColor;
    private javax.swing.JLabel lblPrecioUnitario;
    private javax.swing.JTextField txtPrecioUnitario;
    private javax.swing.JLabel lblStock;
    private javax.swing.JTextField txtStock;
    private javax.swing.JLabel lblModeloZapato;
    private javax.swing.JComboBox<Object> cmbModeloZapato;
    // End of variables declaration//GEN-END:variables
}
