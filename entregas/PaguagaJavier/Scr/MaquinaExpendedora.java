public class MaquinaExpendedora {
    private Lista canales;
    private Lista tubosCambio;
    private Pila cajaExceso;
    private TecladoCodigo teclado;
    private int saldoInsertadoEnCentimos;
    private boolean falloMecanicoSimulado;
    private int codigoPendienteTarjeta;
    private Lista historialVentas;
    private int contadorVentas;
    private ArbolBinario menuCategorias;

    public MaquinaExpendedora(int capacidadPorTubo) {
        this.canales = new Lista();
        this.tubosCambio = new Lista();
        this.cajaExceso = new Pila();
        this.teclado = new TecladoCodigo();
        this.saldoInsertadoEnCentimos = 0;
        this.falloMecanicoSimulado = false;
        this.codigoPendienteTarjeta = -1;
        this.historialVentas = new Lista();
        this.contadorVentas = 0;
        this.menuCategorias = new ArbolBinario();

        tubosCambio.agregarAlFinal(new TuboMonedas(200, capacidadPorTubo));
        tubosCambio.agregarAlFinal(new TuboMonedas(100, capacidadPorTubo));
        tubosCambio.agregarAlFinal(new TuboMonedas(50, capacidadPorTubo));
        tubosCambio.agregarAlFinal(new TuboMonedas(20, capacidadPorTubo));
        tubosCambio.agregarAlFinal(new TuboMonedas(10, capacidadPorTubo));
        tubosCambio.agregarAlFinal(new TuboMonedas(5, capacidadPorTubo));
    }

    public void registrarCanal(int codigo, String nombreProducto, int precioEnCentimos, int cantidadInicial) {
        Producto producto = new Producto(nombreProducto, precioEnCentimos);
        Canal nuevoCanal = new Canal(codigo, producto);
        nuevoCanal.reponerUnidades(cantidadInicial);
        canales.agregarAlFinal(nuevoCanal);
    }

    public void cargarMonedasEnTubo(int valorEnCentimos, int cantidad) {
        TuboMonedas tuboObjetivo = buscarTuboPorValor(valorEnCentimos);
        if (tuboObjetivo == null) {
            return;
        }
        for (int contador = 0; contador < cantidad; contador++) {
            tuboObjetivo.insertarMoneda(new Moneda(valorEnCentimos));
        }
    }

    public void activarFalloMecanicoSimulado() {
        this.falloMecanicoSimulado = true;
    }

    public int obtenerSaldoInsertadoEnCentimos() {
        return saldoInsertadoEnCentimos;
    }

    public TecladoCodigo obtenerTeclado() {
        return teclado;
    }

    public int obtenerCantidadEnCajaExceso() {
        return cajaExceso.obtenerCantidad();
    }

    public Lista obtenerHistorialVentas() {
        return historialVentas;
    }

    public void establecerMenuCategorias(ArbolBinario menuCategorias) {
        this.menuCategorias = menuCategorias;
    }

    public ArbolBinario obtenerMenuCategorias() {
        return menuCategorias;
    }

    public boolean insertarMoneda(int valorEnCentimos) {
        if (!Moneda.esValorValido(valorEnCentimos)) {
            System.out.println("Moneda no aceptada.");
            return false;
        }
        Moneda moneda = new Moneda(valorEnCentimos);
        TuboMonedas tuboDestino = buscarTuboPorValor(valorEnCentimos);
        if (tuboDestino.estaLleno()) {
            cajaExceso.apilar(moneda);
            System.out.println("Tubo de " + Moneda.formatearCentimos(valorEnCentimos) + " lleno: moneda enviada a caja de exceso.");
        } else {
            tuboDestino.insertarMoneda(moneda);
        }
        saldoInsertadoEnCentimos = saldoInsertadoEnCentimos + valorEnCentimos;
        System.out.println("Saldo actual: " + Moneda.formatearCentimos(saldoInsertadoEnCentimos));
        return true;
    }

    public void cancelarOperacion() {
        teclado.limpiar();
        codigoPendienteTarjeta = -1;
        if (saldoInsertadoEnCentimos == 0) {
            System.out.println("Operacion cancelada. No habia saldo insertado.");
            return;
        }
        System.out.println("Operacion cancelada por el usuario.");
        devolverEfectivoActual();
    }

    public boolean confirmarCompra() {
        if (!teclado.estaCompleto()) {
            System.out.println("Debe introducir un codigo de dos digitos.");
            return false;
        }
        int codigoSeleccionado = teclado.obtenerCodigoCompleto();
        teclado.limpiar();

        Canal canalSeleccionado = buscarCanal(codigoSeleccionado);
        if (canalSeleccionado == null) {
            System.out.println("El codigo " + codigoSeleccionado + " no existe. Pedido cancelado.");
            devolverEfectivoActual();
            return false;
        }

        if (canalSeleccionado.estaVacio()) {
            System.out.println("Producto agotado en canal " + codigoSeleccionado + ". Pedido cancelado.");
            devolverEfectivoActual();
            return false;
        }

        int precioProducto = canalSeleccionado.obtenerProductoReferencia().obtenerPrecioEnCentimos();
        if (saldoInsertadoEnCentimos < precioProducto) {
            int faltante = precioProducto - saldoInsertadoEnCentimos;
            System.out.println("Saldo insuficiente. Faltan " + Moneda.formatearCentimos(faltante) + ".");
            return false;
        }

        int cambioNecesario = saldoInsertadoEnCentimos - precioProducto;
        Lista planCambio = calcularPlanCambio(cambioNecesario);
        if (planCambio == null) {
            System.out.println("No hay cambio disponible para esta compra. Pedido cancelado.");
            devolverEfectivoActual();
            return false;
        }

        if (falloMecanicoSimulado) {
            falloMecanicoSimulado = false;
            System.out.println("No se pudo dispensar el producto. Por favor probar mas tarde.");
            devolverEfectivoActual();
            return false;
        }

        Producto productoEntregado = canalSeleccionado.dispensarUnidad();
        System.out.println("Dispensado: " + productoEntregado.obtenerNombre() + " (canal " + codigoSeleccionado + ").");
        entregarMonedasSegunPlan(planCambio, cambioNecesario);
        saldoInsertadoEnCentimos = 0;
        registrarVenta(codigoSeleccionado, productoEntregado, "EFECTIVO", PagoTarjeta.ESTADO_APROBADO);
        return true;
    }

    public boolean iniciarPagoConTarjeta() {
        if (saldoInsertadoEnCentimos > 0) {
            System.out.println("Devolviendo efectivo previo antes de iniciar pago con tarjeta.");
            devolverEfectivoActual();
        }
        if (!teclado.estaCompleto()) {
            System.out.println("Debe introducir un codigo de dos digitos para pagar con tarjeta.");
            return false;
        }
        int codigoSeleccionado = teclado.obtenerCodigoCompleto();
        teclado.limpiar();

        Canal canalSeleccionado = buscarCanal(codigoSeleccionado);
        if (canalSeleccionado == null) {
            System.out.println("El codigo " + codigoSeleccionado + " no existe. Pago con tarjeta cancelado.");
            codigoPendienteTarjeta = -1;
            return false;
        }
        if (canalSeleccionado.estaVacio()) {
            System.out.println("Producto agotado en canal " + codigoSeleccionado + ". Pago con tarjeta cancelado.");
            codigoPendienteTarjeta = -1;
            return false;
        }

        codigoPendienteTarjeta = codigoSeleccionado;
        System.out.println("Codigo " + codigoSeleccionado + " preseleccionado para pago con tarjeta. Introduzca de nuevo el codigo para confirmar.");
        return true;
    }

    public boolean confirmarPagoConTarjeta(String estadoTerminal) {
        if (codigoPendienteTarjeta == -1) {
            System.out.println("No hay ningun pago con tarjeta pendiente de confirmacion.");
            return false;
        }
        if (!teclado.estaCompleto()) {
            System.out.println("Debe introducir la segunda confirmacion de dos digitos.");
            return false;
        }
        int codigoConfirmado = teclado.obtenerCodigoCompleto();
        teclado.limpiar();

        int codigoOperacion = codigoPendienteTarjeta;
        codigoPendienteTarjeta = -1;

        Canal canalSeleccionado = buscarCanal(codigoOperacion);
        if (canalSeleccionado == null || canalSeleccionado.estaVacio()) {
            System.out.println("Producto no disponible para completar el pago. Operacion cancelada.");
            return false;
        }

        int precioProducto = canalSeleccionado.obtenerProductoReferencia().obtenerPrecioEnCentimos();
        PagoTarjeta pagoTarjeta = new PagoTarjeta(codigoOperacion, codigoConfirmado, precioProducto);
        if (!pagoTarjeta.coincidenCodigos()) {
            System.out.println("Doble confirmacion fallida: los codigos no coinciden. Pago cancelado.");
            return false;
        }

        pagoTarjeta.procesarRespuestaTerminal(estadoTerminal);
        String estadoFinal = pagoTarjeta.obtenerEstado();

        if (PagoTarjeta.ESTADO_RECHAZADO.equals(estadoFinal)) {
            System.out.println("Pago con tarjeta rechazado. Operacion cancelada.");
            return false;
        }
        if (PagoTarjeta.ESTADO_TIEMPO_AGOTADO.equals(estadoFinal)) {
            System.out.println("Tiempo agotado en terminal de tarjeta. Por favor probar mas tarde.");
            return false;
        }
        if (!PagoTarjeta.ESTADO_APROBADO.equals(estadoFinal)) {
            System.out.println("Error en terminal de tarjeta. Por favor probar mas tarde.");
            return false;
        }

        if (falloMecanicoSimulado) {
            falloMecanicoSimulado = false;
            System.out.println("No se pudo dispensar el producto. Cargo en tarjeta anulado. Por favor probar mas tarde.");
            return false;
        }

        Producto productoEntregado = canalSeleccionado.dispensarUnidad();
        System.out.println("Pago con tarjeta aprobado (" + Moneda.formatearCentimos(precioProducto) + ").");
        System.out.println("Dispensado: " + productoEntregado.obtenerNombre() + " (canal " + codigoOperacion + ").");
        registrarVenta(codigoOperacion, productoEntregado, "TARJETA", PagoTarjeta.ESTADO_APROBADO);
        return true;
    }

    public void imprimirHistorialVentas() {
        System.out.println("--- HISTORIAL DE VENTAS ---");
        if (historialVentas.estaVacia()) {
            System.out.println("No se han realizado ventas.");
            return;
        }
        int totalEfectivoEnCentimos = 0;
        int totalTarjetaEnCentimos = 0;
        for (int indice = 0; indice < historialVentas.obtenerCantidad(); indice++) {
            RegistroVenta registroVenta = (RegistroVenta) historialVentas.obtenerEnPosicion(indice);
            System.out.println(registroVenta.formatearResumen());
            if ("EFECTIVO".equals(registroVenta.obtenerMetodoPago())) {
                totalEfectivoEnCentimos = totalEfectivoEnCentimos + registroVenta.obtenerPrecioEnCentimos();
            } else if ("TARJETA".equals(registroVenta.obtenerMetodoPago())) {
                totalTarjetaEnCentimos = totalTarjetaEnCentimos + registroVenta.obtenerPrecioEnCentimos();
            }
        }
        int totalGeneralEnCentimos = totalEfectivoEnCentimos + totalTarjetaEnCentimos;
        System.out.println("Total operaciones: " + historialVentas.obtenerCantidad());
        System.out.println("Recaudado en efectivo: " + Moneda.formatearCentimos(totalEfectivoEnCentimos));
        System.out.println("Recaudado con tarjeta: " + Moneda.formatearCentimos(totalTarjetaEnCentimos));
        System.out.println("Recaudacion total: " + Moneda.formatearCentimos(totalGeneralEnCentimos));
    }

    public void mostrarMenuPreorden() {
        System.out.println("--- MENU POR CATEGORIAS (PREORDEN) ---");
        imprimirListaCategorias(menuCategorias.recorrerPreorden());
    }

    public void mostrarMenuInorden() {
        System.out.println("--- MENU POR CATEGORIAS (INORDEN) ---");
        imprimirListaCategorias(menuCategorias.recorrerInorden());
    }

    public void mostrarMenuPostorden() {
        System.out.println("--- MENU POR CATEGORIAS (POSTORDEN) ---");
        imprimirListaCategorias(menuCategorias.recorrerPostorden());
    }

    private void imprimirListaCategorias(Lista listaCategorias) {
        if (listaCategorias.estaVacia()) {
            System.out.println("Menu por categorias vacio.");
            return;
        }
        for (int indice = 0; indice < listaCategorias.obtenerCantidad(); indice++) {
            CategoriaMenu categoriaActual = (CategoriaMenu) listaCategorias.obtenerEnPosicion(indice);
            System.out.println("[Categoria] " + categoriaActual.obtenerNombreCategoria());
            Lista codigos = categoriaActual.obtenerCodigosCanales();
            for (int indiceCanal = 0; indiceCanal < codigos.obtenerCantidad(); indiceCanal++) {
                int codigoCanal = ((Integer) codigos.obtenerEnPosicion(indiceCanal)).intValue();
                Canal canalAsociado = buscarCanal(codigoCanal);
                if (canalAsociado != null) {
                    Producto producto = canalAsociado.obtenerProductoReferencia();
                    System.out.println("   -> Canal " + codigoCanal
                            + ": " + producto.obtenerNombre()
                            + " | " + Moneda.formatearCentimos(producto.obtenerPrecioEnCentimos())
                            + " | Stock: " + canalAsociado.obtenerCantidadUnidades());
                }
            }
        }
    }

    private void registrarVenta(int codigoCanal, Producto producto, String metodoPago, String estadoPago) {
        contadorVentas = contadorVentas + 1;
        RegistroVenta nuevoRegistro = new RegistroVenta(
                contadorVentas,
                codigoCanal,
                producto.obtenerNombre(),
                producto.obtenerPrecioEnCentimos(),
                metodoPago,
                estadoPago
        );
        historialVentas.agregarAlFinal(nuevoRegistro);
    }

    public Canal buscarCanal(int codigo) {
        for (int indice = 0; indice < canales.obtenerCantidad(); indice++) {
            Canal canalActual = (Canal) canales.obtenerEnPosicion(indice);
            if (canalActual.obtenerCodigo() == codigo) {
                return canalActual;
            }
        }
        return null;
    }

    public TuboMonedas buscarTuboPorValor(int valorEnCentimos) {
        for (int indice = 0; indice < tubosCambio.obtenerCantidad(); indice++) {
            TuboMonedas tuboActual = (TuboMonedas) tubosCambio.obtenerEnPosicion(indice);
            if (tuboActual.obtenerValorEnCentimos() == valorEnCentimos) {
                return tuboActual;
            }
        }
        return null;
    }

    private Lista calcularPlanCambio(int montoObjetivo) {
        Lista cantidadesAExtraer = new Lista();
        int montoRestante = montoObjetivo;
        for (int indice = 0; indice < tubosCambio.obtenerCantidad(); indice++) {
            TuboMonedas tuboActual = (TuboMonedas) tubosCambio.obtenerEnPosicion(indice);
            int valorMoneda = tuboActual.obtenerValorEnCentimos();
            int disponibles = tuboActual.obtenerCantidad();
            int usadas = 0;
            while (usadas < disponibles && montoRestante >= valorMoneda) {
                montoRestante = montoRestante - valorMoneda;
                usadas = usadas + 1;
            }
            cantidadesAExtraer.agregarAlFinal(Integer.valueOf(usadas));
        }
        if (montoRestante != 0) {
            return null;
        }
        return cantidadesAExtraer;
    }

    private void entregarMonedasSegunPlan(Lista planCambio, int totalCambio) {
        if (totalCambio == 0) {
            System.out.println("Importe exacto. Sin cambio.");
            return;
        }
        System.out.print("Devolviendo " + Moneda.formatearCentimos(totalCambio) + " en monedas:");
        for (int indice = 0; indice < tubosCambio.obtenerCantidad(); indice++) {
            TuboMonedas tuboActual = (TuboMonedas) tubosCambio.obtenerEnPosicion(indice);
            int cantidadAExtraer = ((Integer) planCambio.obtenerEnPosicion(indice)).intValue();
            for (int contador = 0; contador < cantidadAExtraer; contador++) {
                Moneda monedaExtraida = tuboActual.extraerMoneda();
                if (monedaExtraida != null) {
                    System.out.print(" [" + Moneda.formatearCentimos(monedaExtraida.obtenerValorEnCentimos()) + "]");
                }
            }
        }
        System.out.println();
    }

    private void devolverEfectivoActual() {
        Lista planDevolucion = calcularPlanCambio(saldoInsertadoEnCentimos);
        if (planDevolucion != null) {
            entregarMonedasSegunPlan(planDevolucion, saldoInsertadoEnCentimos);
            saldoInsertadoEnCentimos = 0;
            return;
        }
        int montoRestante = saldoInsertadoEnCentimos;
        System.out.print("Devolviendo efectivo disponible:");
        for (int indice = 0; indice < tubosCambio.obtenerCantidad(); indice++) {
            TuboMonedas tuboActual = (TuboMonedas) tubosCambio.obtenerEnPosicion(indice);
            int valorMoneda = tuboActual.obtenerValorEnCentimos();
            while (!tuboActual.estaVacio() && montoRestante >= valorMoneda) {
                Moneda monedaExtraida = tuboActual.extraerMoneda();
                montoRestante = montoRestante - monedaExtraida.obtenerValorEnCentimos();
                System.out.print(" [" + Moneda.formatearCentimos(monedaExtraida.obtenerValorEnCentimos()) + "]");
            }
        }
        System.out.println();
        if (montoRestante > 0) {
            System.out.println("Faltan " + Moneda.formatearCentimos(montoRestante) + " por devolver. Por favor probar mas tarde.");
        }
        saldoInsertadoEnCentimos = 0;
    }
}