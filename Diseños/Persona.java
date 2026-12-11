package Diseños;

import javax.swing.table.DefaultTableModel;

public class Persona extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Persona.class.getName());
    private DefaultTableModel modeloTabla;

    public Persona() {
        database.database.inicializarDatos();
        initComponents();
        modeloTabla = new DefaultTableModel(new String[]{"Rol", "ID", "Tipo Doc", "Documento", "Nombre", "Apellido", "Teléfono", "Correo"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblDatos.setModel(modeloTabla);
        cargarTabla();
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Zapatos.Cliente c : database.database.clientes) {
            modeloTabla.addRow(new Object[]{
                "Cliente", c.getId(),
                c.getTipoDocumento() != null ? c.getTipoDocumento().toString() : "",
                c.getNumeroDocumento(), c.getNombre(), c.getApellido(), c.getTelefono(), c.getCorreo()
            });
        }
        for (Zapatos.Trabajador t : database.database.trabajadores) {
            modeloTabla.addRow(new Object[]{
                "Trabajador", t.getId(),
                t.getTipoDocumento() != null ? t.getTipoDocumento().toString() : "",
                t.getNumeroDocumento(), t.getNombre(), t.getApellido(), t.getTelefono(), t.getCorreo()
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        pnlCentral = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnClientes = new javax.swing.JButton();
        btnTrabajadores = new javax.swing.JButton();
        btnRefrescar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Directorio General de Personas");
        setPreferredSize(new java.awt.Dimension(900, 540));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Directorio General de Personas (Clientes y Trabajadores)");
        pnlHeader.add(lblTitulo, java.awt.BorderLayout.WEST);

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlCentral.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 16, 12, 16));
        pnlCentral.setLayout(new java.awt.BorderLayout(10, 10));

        tblDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {}
        ));
        jScrollPane1.setViewportView(tblDatos);

        pnlCentral.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pnlBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 12, 8));

        btnClientes.setBackground(new java.awt.Color(44, 82, 130));
        btnClientes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnClientes.setForeground(new java.awt.Color(255, 255, 255));
        btnClientes.setText("Gestionar Clientes");
        btnClientes.addActionListener(this::btnClientesActionPerformed);
        pnlBotones.add(btnClientes);

        btnTrabajadores.setBackground(new java.awt.Color(44, 82, 130));
        btnTrabajadores.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTrabajadores.setForeground(new java.awt.Color(255, 255, 255));
        btnTrabajadores.setText("Gestionar Trabajadores");
        btnTrabajadores.addActionListener(this::btnTrabajadoresActionPerformed);
        pnlBotones.add(btnTrabajadores);

        btnRefrescar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRefrescar.setText("Actualizar Vista");
        btnRefrescar.addActionListener(this::btnRefrescarActionPerformed);
        pnlBotones.add(btnRefrescar);

        btnVolver.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnVolver.setText("Cerrar");
        btnVolver.addActionListener(this::btnVolverActionPerformed);
        pnlBotones.add(btnVolver);

        pnlCentral.add(pnlBotones, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlCentral, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
        new Cliente().setVisible(true);
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnTrabajadoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTrabajadoresActionPerformed
        new Trabajador().setVisible(true);
    }//GEN-LAST:event_btnTrabajadoresActionPerformed

    private void btnRefrescarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarActionPerformed
        cargarTabla();
    }//GEN-LAST:event_btnRefrescarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Persona().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnRefrescar;
    private javax.swing.JButton btnTrabajadores;
    private javax.swing.JButton btnVolver;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlCentral;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JTable tblDatos;
    // End of variables declaration//GEN-END:variables
}
