package database;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import Zapatos.*;

public class database {

    public static final List<TipoDocumento> tiposDocumento = new ArrayList<>();
    public static final List<Persona> personas = new ArrayList<>();
    public static final List<CategoriaCliente> categoriasCliente = new ArrayList<>();
    public static final List<Cliente> clientes = new ArrayList<>();
    public static final List<DireccionEnvio> direccionesEnvio = new ArrayList<>();

    public static final List<AreaEmpresa> areasEmpresa = new ArrayList<>();
    public static final List<NivelEducativo> nivelesEducativos = new ArrayList<>();
    public static final List<Sexo> sexos = new ArrayList<>();
    public static final List<Cargo> cargos = new ArrayList<>();
    public static final List<Turno> turnos = new ArrayList<>();
    public static final List<TipoContrato> tiposContrato = new ArrayList<>();
    public static final List<Trabajador> trabajadores = new ArrayList<>();
    public static final List<Contrato> contratos = new ArrayList<>();
    public static final List<Nomina> nominas = new ArrayList<>();

    public static final List<ModeloZapato> modelosZapato = new ArrayList<>();
    public static final List<VarianteZapato> variantesZapato = new ArrayList<>();
    public static final List<MateriaPrima> materiasPrimas = new ArrayList<>();
    public static final List<FichaTecnica> fichasTecnicas = new ArrayList<>();

    public static final List<Proveedor> proveedores = new ArrayList<>();
    public static final List<Bodega> bodegas = new ArrayList<>();
    public static final List<LoteMateriaPrima> lotesMateriaPrima = new ArrayList<>();
    public static final List<OrdenCompra> ordenesCompra = new ArrayList<>();
    public static final List<DetalleOrdenCompra> detallesOrdenCompra = new ArrayList<>();
    public static final List<RecepcionCompra> recepcionesCompra = new ArrayList<>();
    public static final List<DetalleRecepcion> detallesRecepcion = new ArrayList<>();

    public static final List<EstadoPedido> estadosPedido = new ArrayList<>();
    public static final List<Pedido> pedidos = new ArrayList<>();
    public static final List<DetallePedido> detallesPedido = new ArrayList<>();
    public static final List<Factura> facturas = new ArrayList<>();
    public static final List<MetodoPago> metodosPago = new ArrayList<>();
    public static final List<Pago> pagos = new ArrayList<>();
    public static final List<Devolucion> devoluciones = new ArrayList<>();
    public static final List<NotaCredito> notasCredito = new ArrayList<>();

    public static final List<Vehiculo> vehiculos = new ArrayList<>();
    public static final List<Envio> envios = new ArrayList<>();

    public static final List<EstadoProduccion> estadosProduccion = new ArrayList<>();
    public static final List<EtapaProduccion> etapasProduccion = new ArrayList<>();
    public static final List<OrdenProduccion> ordenesProduccion = new ArrayList<>();

    private static boolean inicializado = false;

    public static int siguienteId(List<? extends Entidad> lista) {
        int max = 0;
        for (Entidad e : lista) {
            if (e.getId() > max) {
                max = e.getId();
            }
        }
        return max + 1;
    }

    private static <T extends Entidad> T agregarConId(List<T> lista, T entidad) {
        entidad.setId(siguienteId(lista));
        lista.add(entidad);
        return entidad;
    }

    public static void inicializarDatos() {
        if (inicializado) {
            return;
        }
        inicializado = true;

        // Catálogos base
        TipoDocumento tdCC = agregarConId(tiposDocumento, new TipoDocumento("CC"));
        agregarConId(tiposDocumento, new TipoDocumento("CE"));
        agregarConId(tiposDocumento, new TipoDocumento("NIT"));
        agregarConId(tiposDocumento, new TipoDocumento("TI"));

        CategoriaCliente catMay = agregarConId(categoriasCliente, new CategoriaCliente("Mayorista"));
        agregarConId(categoriasCliente, new CategoriaCliente("Minorista"));
        agregarConId(categoriasCliente, new CategoriaCliente("Distribuidor"));
        agregarConId(categoriasCliente, new CategoriaCliente("Corporativo"));

        NivelEducativo nivTec = agregarConId(nivelesEducativos, new NivelEducativo("Técnico"));
        agregarConId(nivelesEducativos, new NivelEducativo("Tecnólogo"));
        agregarConId(nivelesEducativos, new NivelEducativo("Profesional"));

        Sexo sexM = agregarConId(sexos, new Sexo("Masculino"));
        agregarConId(sexos, new Sexo("Femenino"));

        AreaEmpresa areaProd = agregarConId(areasEmpresa, new AreaEmpresa("Producción"));
        agregarConId(areasEmpresa, new AreaEmpresa("Bodega"));
        agregarConId(areasEmpresa, new AreaEmpresa("Ventas"));
        agregarConId(areasEmpresa, new AreaEmpresa("Administración"));

        Cargo cargoSup = agregarConId(cargos, new Cargo("Cortador"));
        agregarConId(cargos, new Cargo("Guarnecedor"));
        agregarConId(cargos, new Cargo("Soldador"));
        agregarConId(cargos, new Cargo("Auxiliar de bodega"));
        agregarConId(cargos, new Cargo("Supervisor"));

        Turno turnoMan = agregarConId(turnos, new Turno("Mañana"));
        agregarConId(turnos, new Turno("Tarde"));
        agregarConId(turnos, new Turno("Noche"));

        TipoContrato tcIndef = agregarConId(tiposContrato, new TipoContrato("Término Indefinido"));
        agregarConId(tiposContrato, new TipoContrato("Término Fijo"));
        agregarConId(tiposContrato, new TipoContrato("Obra o Labor"));

        EstadoPedido epPend = agregarConId(estadosPedido, new EstadoPedido("Pendiente"));
        agregarConId(estadosPedido, new EstadoPedido("En producción"));
        agregarConId(estadosPedido, new EstadoPedido("Despachado"));
        agregarConId(estadosPedido, new EstadoPedido("Cancelado"));

        EstadoProduccion eprProg = agregarConId(estadosProduccion, new EstadoProduccion("Programada"));
        agregarConId(estadosProduccion, new EstadoProduccion("En proceso"));
        agregarConId(estadosProduccion, new EstadoProduccion("Terminada"));
        agregarConId(estadosProduccion, new EstadoProduccion("Pausada"));

        agregarConId(etapasProduccion, new EtapaProduccion("Corte"));
        agregarConId(etapasProduccion, new EtapaProduccion("Aparado"));
        agregarConId(etapasProduccion, new EtapaProduccion("Montado"));
        agregarConId(etapasProduccion, new EtapaProduccion("Suelado"));
        agregarConId(etapasProduccion, new EtapaProduccion("Terminado"));

        MetodoPago mpTrans = agregarConId(metodosPago, new MetodoPago("Transferencia"));
        agregarConId(metodosPago, new MetodoPago("Efectivo"));
        agregarConId(metodosPago, new MetodoPago("Tarjeta"));

        Vehiculo veh1 = agregarConId(vehiculos, new Vehiculo("Camión de reparto"));
        agregarConId(vehiculos, new Vehiculo("Furgoneta"));

        // Datos de ejemplo para probar relaciones de inmediato
        Bodega bod1 = agregarConId(bodegas, new Bodega(1001L, "Bodega Principal", "Zona Industrial Norte"));
        Proveedor prov1 = agregarConId(proveedores, new Proveedor(900123456L, "Cueros del Caribe S.A.S.", 3001234567L, "ventas@cueroscaribe.com", "Calle 30 # 12-45"));
        MateriaPrima mp1 = agregarConId(materiasPrimas, new MateriaPrima("Cuero Vacuno Negro", "Metros", 150));
        agregarConId(materiasPrimas, new MateriaPrima("Suela Caucho Antideslizante", "Pares", 300));

        ModeloZapato mod1 = agregarConId(modelosZapato, new ModeloZapato("REF-001", "Botín Clásico Urbano"));
        VarianteZapato var1 = agregarConId(variantesZapato, new VarianteZapato("40", "Negro", 145000.0, 25, mod1));
        agregarConId(fichasTecnicas, new FichaTecnica(0.8, mp1, var1));

        Cliente cli1 = agregarConId(clientes, new Cliente("Carlos", "Mendoza", 1045678901L, "Cra 45 # 72-10", 3109876543L, "carlos.mendoza@correo.com", tdCC, catMay));
        personas.add(cli1);

        Trabajador trab1 = agregarConId(trabajadores, new Trabajador("Laura", "Gómez", 1045112233L, "Calle 80 # 25-14", 3154455667L, "laura.gomez@empresa.com", tdCC, areaProd, nivTec, sexM, cargoSup, turnoMan));
        personas.add(trab1);

        Contrato cont1 = agregarConId(contratos, new Contrato(LocalDate.of(2025, 1, 15), LocalDate.of(2026, 1, 15), 2200000.0, trab1, tcIndef));
        agregarConId(nominas, new Nomina("2025-10 Quincena 1", 176000.0, cont1, trab1));

        DireccionEnvio dir1 = agregarConId(direccionesEnvio, new DireccionEnvio("Cra 45 # 72-10 Local 2", "Barranquilla", "Atlántico", 3109876543L, cli1));
        Pedido ped1 = agregarConId(pedidos, new Pedido(LocalDate.now(), 1450000.0, cli1, dir1, epPend, trab1));
        agregarConId(detallesPedido, new DetallePedido(10, 145000.0, ped1, var1));
        Factura fac1 = agregarConId(facturas, new Factura("FAC-0001", LocalDate.now(), 1450000.0, 275500.0, 1725500.0, ped1));
        agregarConId(pagos, new Pago(LocalDate.now(), 1725500.0, "TRX-9001", fac1, mpTrans));
        agregarConId(envios, new Envio(70001234L, LocalDate.now(), LocalDate.now().plusDays(3), "En tránsito", ped1, veh1, dir1));
        agregarConId(ordenesProduccion, new OrdenProduccion(LocalDate.now(), LocalDate.now().plusDays(7), 20, var1, trab1, eprProg, ped1));
        agregarConId(lotesMateriaPrima, new LoteMateriaPrima(5001L, LocalDate.now(), 50.0, prov1, bod1, mp1));
    }
}
