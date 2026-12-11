package Diseños;

public class MenuPrincipal extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MenuPrincipal.class.getName());

    public MenuPrincipal() {
        database.database.inicializarDatos();
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        tabModulos = new javax.swing.JTabbedPane();
        pnlPersonas = new javax.swing.JPanel();
        btnCliente = new javax.swing.JButton();
        btnTrabajador = new javax.swing.JButton();
        btnContrato = new javax.swing.JButton();
        btnNomina = new javax.swing.JButton();
        btnPersona = new javax.swing.JButton();
        pnlProduccion = new javax.swing.JPanel();
        btnModeloZapato = new javax.swing.JButton();
        btnVarianteZapato = new javax.swing.JButton();
        btnFichaTecnica = new javax.swing.JButton();
        btnOrdenProduccion = new javax.swing.JButton();
        btnEtapaProduccion = new javax.swing.JButton();
        pnlInventario = new javax.swing.JPanel();
        btnBodega = new javax.swing.JButton();
        btnMateriaPrima = new javax.swing.JButton();
        btnProveedor = new javax.swing.JButton();
        btnLoteMateriaPrima = new javax.swing.JButton();
        btnOrdenCompra = new javax.swing.JButton();
        btnDetalleOrdenCompra = new javax.swing.JButton();
        btnRecepcionCompra = new javax.swing.JButton();
        btnDetalleRecepcion = new javax.swing.JButton();
        pnlVentas = new javax.swing.JPanel();
        btnPedido = new javax.swing.JButton();
        btnDetallepedido = new javax.swing.JButton();
        btnFactura = new javax.swing.JButton();
        btnPago = new javax.swing.JButton();
        btnDevolucion = new javax.swing.JButton();
        btnNotaCredito = new javax.swing.JButton();
        pnlLogistica = new javax.swing.JPanel();
        btnDireccionEnvio = new javax.swing.JButton();
        btnVehiculo = new javax.swing.JButton();
        btnEnvio = new javax.swing.JButton();
        btnEntidad = new javax.swing.JButton();
        pnlCatalogos = new javax.swing.JPanel();
        btnTipoDocumento = new javax.swing.JButton();
        btnCategoriaCliente = new javax.swing.JButton();
        btnAreaEmpresa = new javax.swing.JButton();
        btnNivelEducativo = new javax.swing.JButton();
        btnSexo = new javax.swing.JButton();
        btnCargo = new javax.swing.JButton();
        btnTurno = new javax.swing.JButton();
        btnTipoContrato = new javax.swing.JButton();
        btnEstadoPedido = new javax.swing.JButton();
        btnEstadoProduccion = new javax.swing.JButton();
        btnMetododePago = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema de Gestión - Fábrica de Calzado");
        setPreferredSize(new java.awt.Dimension(960, 560));

        pnlHeader.setBackground(new java.awt.Color(27, 54, 93));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 22, 16, 22));
        pnlHeader.setLayout(new java.awt.BorderLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("SISTEMA INTEGRAL DE GESTIÓN — FÁBRICA DE CALZADO");
        pnlHeader.add(lblTitulo, java.awt.BorderLayout.NORTH);

        lblSubtitulo.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(226, 232, 240));
        lblSubtitulo.setText("Seleccione un módulo para administrar registros (CRUD completo en memoria)");
        pnlHeader.add(lblSubtitulo, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        tabModulos.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N

        pnlPersonas.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        pnlPersonas.setLayout(new java.awt.GridLayout(0, 3, 14, 14));
        btnCliente.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCliente.setText("Clientes");
        btnCliente.addActionListener(this::btnClienteActionPerformed);
        pnlPersonas.add(btnCliente);
        btnTrabajador.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTrabajador.setText("Trabajadores");
        btnTrabajador.addActionListener(this::btnTrabajadorActionPerformed);
        pnlPersonas.add(btnTrabajador);
        btnContrato.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnContrato.setText("Contratos");
        btnContrato.addActionListener(this::btnContratoActionPerformed);
        pnlPersonas.add(btnContrato);
        btnNomina.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnNomina.setText("Nómina");
        btnNomina.addActionListener(this::btnNominaActionPerformed);
        pnlPersonas.add(btnNomina);
        btnPersona.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnPersona.setText("Directorio Personas");
        btnPersona.addActionListener(this::btnPersonaActionPerformed);
        pnlPersonas.add(btnPersona);
        tabModulos.addTab("Personas y RRHH", pnlPersonas);

        pnlProduccion.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        pnlProduccion.setLayout(new java.awt.GridLayout(0, 3, 14, 14));
        btnModeloZapato.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnModeloZapato.setText("Modelos de Zapato");
        btnModeloZapato.addActionListener(this::btnModeloZapatoActionPerformed);
        pnlProduccion.add(btnModeloZapato);
        btnVarianteZapato.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnVarianteZapato.setText("Variantes de Zapato");
        btnVarianteZapato.addActionListener(this::btnVarianteZapatoActionPerformed);
        pnlProduccion.add(btnVarianteZapato);
        btnFichaTecnica.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnFichaTecnica.setText("Fichas Técnicas");
        btnFichaTecnica.addActionListener(this::btnFichaTecnicaActionPerformed);
        pnlProduccion.add(btnFichaTecnica);
        btnOrdenProduccion.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnOrdenProduccion.setText("Órdenes de Producción");
        btnOrdenProduccion.addActionListener(this::btnOrdenProduccionActionPerformed);
        pnlProduccion.add(btnOrdenProduccion);
        btnEtapaProduccion.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnEtapaProduccion.setText("Etapas de Producción");
        btnEtapaProduccion.addActionListener(this::btnEtapaProduccionActionPerformed);
        pnlProduccion.add(btnEtapaProduccion);
        tabModulos.addTab("Producción", pnlProduccion);

        pnlInventario.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        pnlInventario.setLayout(new java.awt.GridLayout(0, 3, 14, 14));
        btnBodega.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBodega.setText("Bodegas");
        btnBodega.addActionListener(this::btnBodegaActionPerformed);
        pnlInventario.add(btnBodega);
        btnMateriaPrima.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnMateriaPrima.setText("Materias Primas");
        btnMateriaPrima.addActionListener(this::btnMateriaPrimaActionPerformed);
        pnlInventario.add(btnMateriaPrima);
        btnProveedor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnProveedor.setText("Proveedores");
        btnProveedor.addActionListener(this::btnProveedorActionPerformed);
        pnlInventario.add(btnProveedor);
        btnLoteMateriaPrima.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnLoteMateriaPrima.setText("Lotes Materia Prima");
        btnLoteMateriaPrima.addActionListener(this::btnLoteMateriaPrimaActionPerformed);
        pnlInventario.add(btnLoteMateriaPrima);
        btnOrdenCompra.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnOrdenCompra.setText("Órdenes de Compra");
        btnOrdenCompra.addActionListener(this::btnOrdenCompraActionPerformed);
        pnlInventario.add(btnOrdenCompra);
        btnDetalleOrdenCompra.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDetalleOrdenCompra.setText("Detalle Orden Compra");
        btnDetalleOrdenCompra.addActionListener(this::btnDetalleOrdenCompraActionPerformed);
        pnlInventario.add(btnDetalleOrdenCompra);
        btnRecepcionCompra.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnRecepcionCompra.setText("Recepción de Compras");
        btnRecepcionCompra.addActionListener(this::btnRecepcionCompraActionPerformed);
        pnlInventario.add(btnRecepcionCompra);
        btnDetalleRecepcion.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDetalleRecepcion.setText("Detalle de Recepción");
        btnDetalleRecepcion.addActionListener(this::btnDetalleRecepcionActionPerformed);
        pnlInventario.add(btnDetalleRecepcion);
        tabModulos.addTab("Inventario y Compras", pnlInventario);

        pnlVentas.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        pnlVentas.setLayout(new java.awt.GridLayout(0, 3, 14, 14));
        btnPedido.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnPedido.setText("Pedidos");
        btnPedido.addActionListener(this::btnPedidoActionPerformed);
        pnlVentas.add(btnPedido);
        btnDetallepedido.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDetallepedido.setText("Detalle de Pedido");
        btnDetallepedido.addActionListener(this::btnDetallepedidoActionPerformed);
        pnlVentas.add(btnDetallepedido);
        btnFactura.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnFactura.setText("Facturas");
        btnFactura.addActionListener(this::btnFacturaActionPerformed);
        pnlVentas.add(btnFactura);
        btnPago.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnPago.setText("Pagos");
        btnPago.addActionListener(this::btnPagoActionPerformed);
        pnlVentas.add(btnPago);
        btnDevolucion.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDevolucion.setText("Devoluciones");
        btnDevolucion.addActionListener(this::btnDevolucionActionPerformed);
        pnlVentas.add(btnDevolucion);
        btnNotaCredito.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnNotaCredito.setText("Notas de Crédito");
        btnNotaCredito.addActionListener(this::btnNotaCreditoActionPerformed);
        pnlVentas.add(btnNotaCredito);
        tabModulos.addTab("Ventas y Facturación", pnlVentas);

        pnlLogistica.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        pnlLogistica.setLayout(new java.awt.GridLayout(0, 3, 14, 14));
        btnDireccionEnvio.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDireccionEnvio.setText("Direcciones de Envío");
        btnDireccionEnvio.addActionListener(this::btnDireccionEnvioActionPerformed);
        pnlLogistica.add(btnDireccionEnvio);
        btnVehiculo.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnVehiculo.setText("Vehículos");
        btnVehiculo.addActionListener(this::btnVehiculoActionPerformed);
        pnlLogistica.add(btnVehiculo);
        btnEnvio.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnEnvio.setText("Envíos");
        btnEnvio.addActionListener(this::btnEnvioActionPerformed);
        pnlLogistica.add(btnEnvio);
        btnEntidad.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnEntidad.setText("Resumen de Entidades");
        btnEntidad.addActionListener(this::btnEntidadActionPerformed);
        pnlLogistica.add(btnEntidad);
        tabModulos.addTab("Logística y Resumen", pnlLogistica);

        pnlCatalogos.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        pnlCatalogos.setLayout(new java.awt.GridLayout(0, 3, 14, 14));
        btnTipoDocumento.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTipoDocumento.setText("Tipos de Documento");
        btnTipoDocumento.addActionListener(this::btnTipoDocumentoActionPerformed);
        pnlCatalogos.add(btnTipoDocumento);
        btnCategoriaCliente.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCategoriaCliente.setText("Categorías de Cliente");
        btnCategoriaCliente.addActionListener(this::btnCategoriaClienteActionPerformed);
        pnlCatalogos.add(btnCategoriaCliente);
        btnAreaEmpresa.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnAreaEmpresa.setText("Áreas de Empresa");
        btnAreaEmpresa.addActionListener(this::btnAreaEmpresaActionPerformed);
        pnlCatalogos.add(btnAreaEmpresa);
        btnNivelEducativo.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnNivelEducativo.setText("Niveles Educativos");
        btnNivelEducativo.addActionListener(this::btnNivelEducativoActionPerformed);
        pnlCatalogos.add(btnNivelEducativo);
        btnSexo.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSexo.setText("Sexos");
        btnSexo.addActionListener(this::btnSexoActionPerformed);
        pnlCatalogos.add(btnSexo);
        btnCargo.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCargo.setText("Cargos");
        btnCargo.addActionListener(this::btnCargoActionPerformed);
        pnlCatalogos.add(btnCargo);
        btnTurno.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTurno.setText("Turnos");
        btnTurno.addActionListener(this::btnTurnoActionPerformed);
        pnlCatalogos.add(btnTurno);
        btnTipoContrato.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTipoContrato.setText("Tipos de Contrato");
        btnTipoContrato.addActionListener(this::btnTipoContratoActionPerformed);
        pnlCatalogos.add(btnTipoContrato);
        btnEstadoPedido.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnEstadoPedido.setText("Estados de Pedido");
        btnEstadoPedido.addActionListener(this::btnEstadoPedidoActionPerformed);
        pnlCatalogos.add(btnEstadoPedido);
        btnEstadoProduccion.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnEstadoProduccion.setText("Estados de Producción");
        btnEstadoProduccion.addActionListener(this::btnEstadoProduccionActionPerformed);
        pnlCatalogos.add(btnEstadoProduccion);
        btnMetododePago.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnMetododePago.setText("Métodos de Pago");
        btnMetododePago.addActionListener(this::btnMetododePagoActionPerformed);
        pnlCatalogos.add(btnMetododePago);
        tabModulos.addTab("Catálogos", pnlCatalogos);

        getContentPane().add(tabModulos, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClienteActionPerformed
        new Cliente().setVisible(true);
    }//GEN-LAST:event_btnClienteActionPerformed
    private void btnTrabajadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTrabajadorActionPerformed
        new Trabajador().setVisible(true);
    }//GEN-LAST:event_btnTrabajadorActionPerformed
    private void btnContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnContratoActionPerformed
        new Contrato().setVisible(true);
    }//GEN-LAST:event_btnContratoActionPerformed
    private void btnNominaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNominaActionPerformed
        new Nomina().setVisible(true);
    }//GEN-LAST:event_btnNominaActionPerformed
    private void btnPersonaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPersonaActionPerformed
        new Persona().setVisible(true);
    }//GEN-LAST:event_btnPersonaActionPerformed
    private void btnModeloZapatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModeloZapatoActionPerformed
        new ModeloZapato().setVisible(true);
    }//GEN-LAST:event_btnModeloZapatoActionPerformed
    private void btnVarianteZapatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVarianteZapatoActionPerformed
        new VarianteZapato().setVisible(true);
    }//GEN-LAST:event_btnVarianteZapatoActionPerformed
    private void btnFichaTecnicaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFichaTecnicaActionPerformed
        new FichaTecnica().setVisible(true);
    }//GEN-LAST:event_btnFichaTecnicaActionPerformed
    private void btnOrdenProduccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdenProduccionActionPerformed
        new OrdenProduccion().setVisible(true);
    }//GEN-LAST:event_btnOrdenProduccionActionPerformed
    private void btnEtapaProduccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEtapaProduccionActionPerformed
        new EtapaProduccion().setVisible(true);
    }//GEN-LAST:event_btnEtapaProduccionActionPerformed
    private void btnBodegaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBodegaActionPerformed
        new Bodega().setVisible(true);
    }//GEN-LAST:event_btnBodegaActionPerformed
    private void btnMateriaPrimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMateriaPrimaActionPerformed
        new MateriaPrima().setVisible(true);
    }//GEN-LAST:event_btnMateriaPrimaActionPerformed
    private void btnProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProveedorActionPerformed
        new Proveedor().setVisible(true);
    }//GEN-LAST:event_btnProveedorActionPerformed
    private void btnLoteMateriaPrimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoteMateriaPrimaActionPerformed
        new LoteMateriaPrima().setVisible(true);
    }//GEN-LAST:event_btnLoteMateriaPrimaActionPerformed
    private void btnOrdenCompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdenCompraActionPerformed
        new OrdenCompra().setVisible(true);
    }//GEN-LAST:event_btnOrdenCompraActionPerformed
    private void btnDetalleOrdenCompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetalleOrdenCompraActionPerformed
        new DetalleOrdenCompra().setVisible(true);
    }//GEN-LAST:event_btnDetalleOrdenCompraActionPerformed
    private void btnRecepcionCompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRecepcionCompraActionPerformed
        new RecepcionCompra().setVisible(true);
    }//GEN-LAST:event_btnRecepcionCompraActionPerformed
    private void btnDetalleRecepcionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetalleRecepcionActionPerformed
        new DetalleRecepcion().setVisible(true);
    }//GEN-LAST:event_btnDetalleRecepcionActionPerformed
    private void btnPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPedidoActionPerformed
        new Pedido().setVisible(true);
    }//GEN-LAST:event_btnPedidoActionPerformed
    private void btnDetallepedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetallepedidoActionPerformed
        new Detallepedido().setVisible(true);
    }//GEN-LAST:event_btnDetallepedidoActionPerformed
    private void btnFacturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFacturaActionPerformed
        new Factura().setVisible(true);
    }//GEN-LAST:event_btnFacturaActionPerformed
    private void btnPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPagoActionPerformed
        new Pago().setVisible(true);
    }//GEN-LAST:event_btnPagoActionPerformed
    private void btnDevolucionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDevolucionActionPerformed
        new Devolucion().setVisible(true);
    }//GEN-LAST:event_btnDevolucionActionPerformed
    private void btnNotaCreditoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNotaCreditoActionPerformed
        new NotaCredito().setVisible(true);
    }//GEN-LAST:event_btnNotaCreditoActionPerformed
    private void btnDireccionEnvioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDireccionEnvioActionPerformed
        new DireccionEnvio().setVisible(true);
    }//GEN-LAST:event_btnDireccionEnvioActionPerformed
    private void btnVehiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVehiculoActionPerformed
        new Vehiculo().setVisible(true);
    }//GEN-LAST:event_btnVehiculoActionPerformed
    private void btnEnvioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnvioActionPerformed
        new Envio().setVisible(true);
    }//GEN-LAST:event_btnEnvioActionPerformed
    private void btnEntidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEntidadActionPerformed
        new Entidad().setVisible(true);
    }//GEN-LAST:event_btnEntidadActionPerformed
    private void btnTipoDocumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTipoDocumentoActionPerformed
        new TipoDocumento().setVisible(true);
    }//GEN-LAST:event_btnTipoDocumentoActionPerformed
    private void btnCategoriaClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCategoriaClienteActionPerformed
        new CategoriaCliente().setVisible(true);
    }//GEN-LAST:event_btnCategoriaClienteActionPerformed
    private void btnAreaEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAreaEmpresaActionPerformed
        new AreaEmpresa().setVisible(true);
    }//GEN-LAST:event_btnAreaEmpresaActionPerformed
    private void btnNivelEducativoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNivelEducativoActionPerformed
        new NivelEducativo().setVisible(true);
    }//GEN-LAST:event_btnNivelEducativoActionPerformed
    private void btnSexoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSexoActionPerformed
        new Sexo().setVisible(true);
    }//GEN-LAST:event_btnSexoActionPerformed
    private void btnCargoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargoActionPerformed
        new Cargo().setVisible(true);
    }//GEN-LAST:event_btnCargoActionPerformed
    private void btnTurnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTurnoActionPerformed
        new Turno().setVisible(true);
    }//GEN-LAST:event_btnTurnoActionPerformed
    private void btnTipoContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTipoContratoActionPerformed
        new TipoContrato().setVisible(true);
    }//GEN-LAST:event_btnTipoContratoActionPerformed
    private void btnEstadoPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadoPedidoActionPerformed
        new EstadoPedido().setVisible(true);
    }//GEN-LAST:event_btnEstadoPedidoActionPerformed
    private void btnEstadoProduccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadoProduccionActionPerformed
        new EstadoProduccion().setVisible(true);
    }//GEN-LAST:event_btnEstadoProduccionActionPerformed
    private void btnMetododePagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMetododePagoActionPerformed
        new MetododePago().setVisible(true);
    }//GEN-LAST:event_btnMetododePagoActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new MenuPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JTabbedPane tabModulos;
    private javax.swing.JPanel pnlPersonas;
    private javax.swing.JButton btnCliente;
    private javax.swing.JButton btnTrabajador;
    private javax.swing.JButton btnContrato;
    private javax.swing.JButton btnNomina;
    private javax.swing.JButton btnPersona;
    private javax.swing.JPanel pnlProduccion;
    private javax.swing.JButton btnModeloZapato;
    private javax.swing.JButton btnVarianteZapato;
    private javax.swing.JButton btnFichaTecnica;
    private javax.swing.JButton btnOrdenProduccion;
    private javax.swing.JButton btnEtapaProduccion;
    private javax.swing.JPanel pnlInventario;
    private javax.swing.JButton btnBodega;
    private javax.swing.JButton btnMateriaPrima;
    private javax.swing.JButton btnProveedor;
    private javax.swing.JButton btnLoteMateriaPrima;
    private javax.swing.JButton btnOrdenCompra;
    private javax.swing.JButton btnDetalleOrdenCompra;
    private javax.swing.JButton btnRecepcionCompra;
    private javax.swing.JButton btnDetalleRecepcion;
    private javax.swing.JPanel pnlVentas;
    private javax.swing.JButton btnPedido;
    private javax.swing.JButton btnDetallepedido;
    private javax.swing.JButton btnFactura;
    private javax.swing.JButton btnPago;
    private javax.swing.JButton btnDevolucion;
    private javax.swing.JButton btnNotaCredito;
    private javax.swing.JPanel pnlLogistica;
    private javax.swing.JButton btnDireccionEnvio;
    private javax.swing.JButton btnVehiculo;
    private javax.swing.JButton btnEnvio;
    private javax.swing.JButton btnEntidad;
    private javax.swing.JPanel pnlCatalogos;
    private javax.swing.JButton btnTipoDocumento;
    private javax.swing.JButton btnCategoriaCliente;
    private javax.swing.JButton btnAreaEmpresa;
    private javax.swing.JButton btnNivelEducativo;
    private javax.swing.JButton btnSexo;
    private javax.swing.JButton btnCargo;
    private javax.swing.JButton btnTurno;
    private javax.swing.JButton btnTipoContrato;
    private javax.swing.JButton btnEstadoPedido;
    private javax.swing.JButton btnEstadoProduccion;
    private javax.swing.JButton btnMetododePago;
    // End of variables declaration//GEN-END:variables
}
