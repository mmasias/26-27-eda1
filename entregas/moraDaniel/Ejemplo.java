public class Ejemplo {

    // Capacidad de cada tubo, en el orden de Monedero.VALORES_ADMITIDOS: 2€, 1€,
    // 50c, 20c, 10c, 5c.
    private static final int[] CAPACIDADES = { 5, 5, 10, 10, 10, 10 };

    public static void main(String[] args) {
        ventaNormalYOrdenDeReposicion();
        casoSaldoInsuficiente();
        casoCanalAgotado();
        casoCodigoInexistente();
        casoSinMonedasParaElCambio();
        casoTuboLleno();
        casoCancelarAMitad();
        pensarCambioVoraz();
        extensionPagoConTarjeta();
        extensionHistorialYMenu();
    }

    private static Maquina montarMaquina() {
        Maquina maquina = new Maquina(CAPACIDADES);
        maquina.instalarCanal(33, "Agua", 90);
        maquina.instalarCanal(45, "Coca-Cola", 150);
        maquina.instalarCanal(23, "Kit Kat", 120);
        maquina.instalarCanal(12, "Patatas", 130);
        maquina.reponer(33, 2, "lunes");
        maquina.reponer(33, 2, "martes");
        maquina.reponer(45, 3, "lunes");
        maquina.reponer(23, 3, "lunes");
        // El canal 12 se deja sin reponer: está agotado.
        maquina.cargarCambio(100, 2);
        maquina.cargarCambio(50, 4);
        maquina.cargarCambio(20, 5);
        maquina.cargarCambio(10, 5);
        maquina.cargarCambio(5, 5);
        return maquina;
    }

    private static void imprimirTitulo(String textoTitulo) {
        System.out.println();
        System.out.println("=== " + textoTitulo + " ===");
    }

    private static void ventaNormalYOrdenDeReposicion() {
        imprimirTitulo("Núcleo: venta normal y orden de reposición (canal 33: 2 del lunes, 2 del martes)");
        Maquina maquina = montarMaquina();
        for (int numeroCompra = 1; numeroCompra <= 3; numeroCompra++) {
            maquina.insertarMoneda(100);
            maquina.seleccionarProducto(33);
        }
        System.out.println("  -> Salen primero las del lunes: la Cola respeta el orden de reposición.");
    }

    private static void casoSaldoInsuficiente() {
        imprimirTitulo("Fase 4 · Saldo insuficiente");
        Maquina maquina = montarMaquina();
        maquina.insertarMoneda(100);
        maquina.seleccionarProducto(45);
        maquina.insertarMoneda(50);
        maquina.seleccionarProducto(45);
        System.out.println("  -> Decisión: no se rechaza ni se devuelve; se pide lo que falta y el saldo se conserva.");
    }

    private static void casoCanalAgotado() {
        imprimirTitulo("Fase 4 · Canal agotado");
        Maquina maquina = montarMaquina();
        maquina.insertarMoneda(200);
        maquina.seleccionarProducto(12);
        maquina.seleccionarProducto(23);
        System.out.println(
                "  -> Decisión: no se devuelve nada automáticamente; el saldo sigue para elegir otro producto.");
    }

    private static void casoCodigoInexistente() {
        imprimirTitulo("Fase 4 · Código inexistente");
        Maquina maquina = montarMaquina();
        maquina.insertarMoneda(100);
        maquina.seleccionarProducto(99);
        maquina.cancelarOperacion();
        System.out.println("  -> Decisión: el saldo no se pierde; se puede marcar otro código o cancelar.");
    }

    private static void casoSinMonedasParaElCambio() {
        imprimirTitulo("Fase 4 · Sin monedas para el cambio (tubos vacíos)");
        Maquina maquina = new Maquina(CAPACIDADES);
        maquina.instalarCanal(33, "Agua", 90);
        maquina.reponer(33, 2, "lunes");
        maquina.mostrarEstado();
        maquina.insertarMoneda(200);
        maquina.seleccionarProducto(33);
        maquina.cancelarOperacion();
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(20);
        maquina.insertarMoneda(20);
        maquina.seleccionarProducto(33);
        System.out
                .println("  -> Decisión: no se vende sin poder dar el cambio exacto. Con importe exacto sí se vende.");
    }

    private static void casoTuboLleno() {
        imprimirTitulo("Fase 4 · Tubo de monedas lleno (tubo de 50 cént. a 10/10)");
        Maquina maquina = montarMaquina();
        maquina.cargarCambio(50, 6);
        maquina.mostrarEstado();
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(50);
        maquina.seleccionarProducto(33);
        maquina.mostrarEstado();
        System.out.println("  -> Decisión: la moneda que sobra va al cajón de recaudación y no cuenta para el cambio.");
    }

    private static void casoCancelarAMitad() {
        imprimirTitulo("Fase 4 · Cancelar a mitad de operación");
        Maquina maquina = montarMaquina();
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(20);
        maquina.insertarMoneda(20);
        maquina.mostrarEstado();
        maquina.cancelarOperacion();
        maquina.mostrarEstado();
        System.out.println(
                "  -> Decisión: se devuelven las MISMAS monedas insertadas (estaban en la Pila, no en los tubos).");
    }

    private static void pensarCambioVoraz() {
        imprimirTitulo("2Think · ¿Falla 'la moneda mayor primero' teniendo monedas suficientes?");
        int[] disponiblesPorValor = { 0, 0, 1, 3, 0, 0 }; // un 50 cént. y tres de 20 cént.
        int importeCambio = 60;
        int[] planCambio = Monedero.planificarCambio(importeCambio, disponiblesPorValor);
        System.out.println(
                "  Tubos: 1 x 0,50 €, 3 x 0,20 €. Hay que devolver " + Formato.formatearEuros(importeCambio) + ".");
        System.out.println(
                "  Voraz: coge 0,50 €, quedan 0,10 € y no hay de 10 -> " + (planCambio == null ? "SIN CAMBIO" : "OK"));
        System.out.println("  Pero 0,20 + 0,20 + 0,20 = 0,60 € sí era posible.");
        System.out.println(
                "  -> Sí falla. En la máquina el fallo es seguro: rechaza la venta y no pierde dinero (ver nota).");
    }

    private static void extensionPagoConTarjeta() {
        imprimirTitulo("Extensión 1 · Pago con tarjeta (aprobado, rechazado, tiempo agotado)");
        Maquina maquina = montarMaquina();
        maquina.pagarConTarjeta(45, new Tarjeta(1000, true));
        maquina.pagarConTarjeta(45, new Tarjeta(100, true));
        maquina.pagarConTarjeta(45, new Tarjeta(1000, false));
        maquina.mostrarEstado();
    }

    private static void extensionHistorialYMenu() {
        imprimirTitulo("Extensiones 2 y 3 · Historial de ventas y menú por categorías");
        Maquina maquina = montarMaquina();
        maquina.insertarMoneda(100);
        maquina.seleccionarProducto(33);
        maquina.pagarConTarjeta(23, new Tarjeta(500, true));
        maquina.insertarMoneda(200);
        maquina.seleccionarProducto(45);
        System.out.println("  Historial (en orden de venta):");
        maquina.mostrarHistorial();
        maquina.agregarCategoria("Bebidas");
        maquina.agregarCategoria("Snacks");
        maquina.asignarCategoria(33, "Bebidas");
        maquina.asignarCategoria(45, "Bebidas");
        maquina.asignarCategoria(23, "Snacks");
        maquina.asignarCategoria(12, "Snacks");
        System.out.println("  Pantalla:");
        maquina.mostrarMenu();
    }
}