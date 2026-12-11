package Diseños;

import javax.swing.table.DefaultTableModel;

public class Entidad extends javax.swing.JFrame {

    private DefaultTableModel modeloTabla;

    public Entidad() {
        database.database.inicializarDatos();
        initComponents();
        modeloTabla = new DefaultTableModel(new String[]{"Entidad", "Registros en Memoria"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblDatos.setModel(modeloTabla);
        cargarResumen();
    }

    private void cargarResumen() {
        modeloTabla.setRowCount(0);
        Object[][] filas = {
            {"Tipos de Documento", database.database.tiposDocumento.size()},
            {"Categorías de Cliente", database.database.categoriasCliente.size()},
            {"Clientes", database.database.clientes.size()},
            {"Direcciones de Envío", database.database.direccionesEnvio.size()},
            {"Áreas de Empresa", database.database.areasEmpresa.size()},
            {"Niveles Educativos", database.database.nivelesEducativos.size()},
            {"Sexos", database.database.sexos.size()},
            {"Cargos", database.database.cargos.size()},
            {"Turnos", database.database.turnos.size()},
            {"Tipos de Contrato", database.database.tiposContrato.size()},
            {"Trabajadores", database.database.trabajadores.size()},
            {"Contratos", database.database.contratos.size()},
            {"Nóminas", database.database.nominas.size()},
            {"Modelos de Zapato", database.database.modelosZapato.size()},
            {"Variantes de Zapato", database.database.variantesZapato.size()},
            {"Materias Primas", database.database.materiasPrimas.size()},
            {"Fichas Técnicas", database.database.fichasTecnicas.size()},
            {"Proveedores", database.database.proveedores.size()},
            {"Bodegas", database.database.bodegas.size()},
            {"Lotes de Materia Prima", database.database.lotesMateriaPrima.size()},
            {"Órdenes de Compra", database.database.ordenesCompra.size()},
            {"Detalles Orden de Compra", database.database.detallesOrdenCompra.size()},
            {"Recepciones de Compra", database.database.recepcionesCompra.size()},
            {"Detalles de Recepción", database.database.detallesRecepcion.size()},
            {"Estados de Pedido", database.database.estadosPedido.size()},
            {"Pedidos", database.database.pedidos.size()},
            {"Detalles de Pedido", database.database.detallesPedido.size()},
            {"Facturas", database.database.facturas.size()},
            {"Métodos de Pago", database.database.metodosPago.size()},
            {"Pagos", database.database.pagos.size()},
            {"Devoluciones", database.database.devoluciones.size()},
            {"Notas de Crédito", database.database.notasCredito.size()},
            {"Vehículos", database.database.vehiculos.size()},
            {"Envíos", database.database.envios.size()},
            {"Estados de Producción", database.database.estadosProduccion.size()},
            {"Etapas de Producción", database.database.etapasProduccion.size()},
            {"Órdenes de Producción", database.database.ordenesProduccion.size()}
        };
        for (Object[] fila : filas) {
            modeloTabla.addRow(fila);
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
        btnRefrescar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Resumen General de Entidades");
        setPreferredSize(new java.awt.Dimension(700, 560));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Resumen General de Entidades del Sistema");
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

        btnRefrescar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRefrescar.setText("Actualizar Conteo");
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

    private void btnRefrescarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarActionPerformed
        cargarResumen();
    }//GEN-LAST:event_btnRefrescarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Entidad().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRefrescar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlCentral;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JTable tblDatos;
    // End of variables declaration//GEN-END:variables
}
