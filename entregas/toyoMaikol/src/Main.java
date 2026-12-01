public final class Main {
    public static void main(String[] args) {
        testCambioImposibleNoModificaEstado();
        testVentaDesviaExcesoYEntregaCambio();
        testCambioEncuentraCombinacionNoCodiciosa();
        testPagoInsuficienteNoModificaEstado();
        System.out.println("Todas las pruebas han pasado.");
    }

    private static void testCambioImposibleNoModificaEstado() {
        MaquinaExpendedora maquina = new MaquinaExpendedora();
        Canal canal = new Canal(1, new Producto("Agua"), 150);
        canal.reponer(1);
        TuboMonedas tubo200 = new TuboMonedas(200, 5);
        TuboMonedas tubo100 = new TuboMonedas(100, 5);
        maquina.agregarCanal(canal);
        maquina.agregarTubo(tubo200);
        maquina.agregarTubo(tubo100);

        maquina.insertarMoneda(200);
        ResultadoVenta resultado = maquina.vender(1);

        comprobar(resultado.getEstado() == EstadoVenta.SIN_CAMBIO_EXACTO,
                "La venta debe abortarse si no hay cambio exacto");
        comprobar(canal.getUnidadesDisponibles() == 1, "No debe dispensar el producto");
        comprobar(maquina.getSaldoTemporalCentimos() == 200,
                "El deposito debe seguir intacto");
        comprobar(tubo200.getCantidad() == 0 && tubo100.getCantidad() == 0,
                "No debe mover monedas a los tubos");
        comprobar(maquina.getCantidadEnCaja() == 0, "No debe recaudar monedas");
    }

    private static void testVentaDesviaExcesoYEntregaCambio() {
        MaquinaExpendedora maquina = new MaquinaExpendedora();
        Canal canal = new Canal(2, new Producto("Cafe"), 150);
        canal.reponer(1);
        TuboMonedas tubo200 = new TuboMonedas(200, 1);
        TuboMonedas tubo50 = new TuboMonedas(50, 2);
        comprobar(tubo200.agregarMoneda(), "Preparar tubo lleno de 200");
        comprobar(tubo50.agregarMoneda(), "Preparar tubo de 50");
        comprobar(tubo50.agregarMoneda(), "Preparar tubo de 50");
        maquina.agregarCanal(canal);
        maquina.agregarTubo(tubo200);
        maquina.agregarTubo(tubo50);

        maquina.insertarMoneda(200);
        ResultadoVenta resultado = maquina.vender(2);

        comprobar(resultado.fueExitosa(), "La venta debe completarse");
        comprobar(resultado.getProducto() == canal.getProducto(),
                "Debe entregarse el producto del canal");
        comprobar(resultado.getCambioCentimos() == 50, "Debe devolver 50 centimos");
        comprobar(resultado.getMonedasCambio().desapilar() == 50,
                "Debe entregar una moneda de 50 centimos");
        comprobar(canal.getUnidadesDisponibles() == 0, "Debe desencolar una unidad");
        comprobar(maquina.getSaldoTemporalCentimos() == 0, "Debe vaciar el deposito temporal");
        comprobar(maquina.getCantidadEnCaja() == 1
                        && maquina.getMonedaEnCaja(0) == 200,
                "La moneda debe desviarse a la caja cuando el tubo esta lleno");
        comprobar(tubo50.getCantidad() == 1, "Debe extraerse una moneda para el cambio");
    }

    private static void testCambioEncuentraCombinacionNoCodiciosa() {
        MaquinaExpendedora maquina = new MaquinaExpendedora();
        Canal canal = new Canal(3, new Producto("Zumo"), 140);
        canal.reponer(1);
        TuboMonedas tubo200 = new TuboMonedas(200, 5);
        TuboMonedas tubo50 = new TuboMonedas(50, 5);
        TuboMonedas tubo20 = new TuboMonedas(20, 5);
        comprobar(tubo50.agregarMoneda(), "Preparar moneda de 50");
        comprobar(tubo20.agregarMoneda(), "Preparar moneda de 20");
        comprobar(tubo20.agregarMoneda(), "Preparar moneda de 20");
        comprobar(tubo20.agregarMoneda(), "Preparar moneda de 20");
        maquina.agregarCanal(canal);
        maquina.agregarTubo(tubo200);
        maquina.agregarTubo(tubo50);
        maquina.agregarTubo(tubo20);

        maquina.insertarMoneda(200);
        ResultadoVenta resultado = maquina.vender(3);

        comprobar(resultado.fueExitosa(), "Debe encontrar un cambio exacto posible");
        comprobar(resultado.getCambioCentimos() == 60, "El cambio debe ser de 60 centimos");
        Pila monedas = resultado.getMonedasCambio();
        comprobar(monedas.tamano() == 3, "Debe devolver tres monedas");
        comprobar(tubo50.getCantidad() == 1 && tubo20.getCantidad() == 0,
                "Debe reservar 20+20+20 en vez de usar 50");
    }

    private static void testPagoInsuficienteNoModificaEstado() {
        MaquinaExpendedora maquina = new MaquinaExpendedora();
        Canal canal = new Canal(4, new Producto("Galletas"), 100);
        canal.reponer(1);
        maquina.agregarCanal(canal);
        maquina.agregarTubo(new TuboMonedas(50, 5));
        maquina.insertarMoneda(50);

        ResultadoVenta resultado = maquina.vender(4);

        comprobar(resultado.getEstado() == EstadoVenta.SALDO_INSUFICIENTE,
                "Debe informar de saldo insuficiente");
        comprobar(maquina.getSaldoTemporalCentimos() == 50,
                "El saldo debe permanecer en el deposito");
        comprobar(canal.getUnidadesDisponibles() == 1, "El producto debe seguir en el canal");
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }
}
