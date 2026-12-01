public class Maquina {

    private final Lista<Canal> canales = new Lista<>();
    private final Monedero monedero;
    private final Pila<Integer> monedasInsertadas = new Pila<>();
    private int saldoEnCentimos = 0;
    private final Lista<Venta> historialVentas = new Lista<>();
    private final Arbol menuCategorias = new Arbol();
    private final Datafono datafono = new Datafono();

    public Maquina(int[] capacidadPorValor) {
        this.monedero = new Monedero(capacidadPorValor);
    }

    public void instalarCanal(int codigo, String nombreProducto, int precioEnCentimos) {
        canales.insertarAlFinal(new Canal(codigo, nombreProducto, precioEnCentimos));
    }

    public void reponer(int codigo, int cantidadUnidades, String diaReposicion) {
        Canal canalBuscado = buscarCanal(codigo);
        if (canalBuscado != null) {
            canalBuscado.reponer(cantidadUnidades, diaReposicion);
        }
    }

    public void cargarCambio(int valorEnCentimos, int cantidadMonedas) {
        monedero.cargarMonedas(valorEnCentimos, cantidadMonedas);
    }

    public void agregarCategoria(String nombreCategoria) {
        menuCategorias.agregarCategoria(nombreCategoria);
    }

    public void asignarCategoria(int codigo, String nombreCategoria) {
        menuCategorias.agregarProducto(nombreCategoria, buscarCanal(codigo));
    }

    public void insertarMoneda(int valorEnCentimos) {
        if (!Monedero.esMonedaValida(valorEnCentimos)) {
            System.out.println("  Moneda de " + valorEnCentimos + " cént. no admitida: cae directa a la bandeja.");
            return;
        }
        monedasInsertadas.apilar(valorEnCentimos);
        saldoEnCentimos = saldoEnCentimos + valorEnCentimos;
        System.out.println("  Inserta " + Formato.formatearEuros(valorEnCentimos)
                + " -> saldo " + Formato.formatearEuros(saldoEnCentimos));
    }

    public void seleccionarProducto(int codigo) {
        System.out.println("  Pulsa " + codigo);
        Canal canalElegido = buscarCanal(codigo);
        if (canalElegido == null) {
            System.out.println("  Código " + codigo + " inexistente. Conserva su saldo: "
                    + Formato.formatearEuros(saldoEnCentimos));
            return;
        }
        if (canalElegido.estaAgotado()) {
            System.out.println(
                    "  " + canalElegido.getNombreProducto() + " AGOTADO. No se dispensa nada. Conserva su saldo: "
                            + Formato.formatearEuros(saldoEnCentimos));
            return;
        }
        int precioEnCentimos = canalElegido.getPrecioEnCentimos();
        if (saldoEnCentimos < precioEnCentimos) {
            System.out.println("  Precio " + Formato.formatearEuros(precioEnCentimos) + ". Faltan "
                    + Formato.formatearEuros(precioEnCentimos - saldoEnCentimos) + ": inserte más monedas o cancele.");
            return;
        }
        int importeCambio = saldoEnCentimos - precioEnCentimos;
        int[] disponiblesPorValor = monedero.calcularDisponibles(contarInsertadasPorValor());
        int[] planCambio = Monedero.planificarCambio(importeCambio, disponiblesPorValor);
        if (planCambio == null) {
            System.out.println("  No hay monedas para devolver " + Formato.formatearEuros(importeCambio)
                    + ". Venta rechazada. Inserte importe exacto o cancele (saldo "
                    + Formato.formatearEuros(saldoEnCentimos) + ").");
            return;
        }
        guardarInsertadasEnMonedero();
        Unidad unidadVendida = canalElegido.dispensarUnidad();
        System.out.println("  Dispensa: " + unidadVendida);
        System.out.println("  Cambio " + Formato.formatearEuros(importeCambio) + ": "
                + Formato.formatearMonedas(monedero.entregarCambio(planCambio)));
        historialVentas
                .insertarAlFinal(new Venta(codigo, canalElegido.getNombreProducto(), precioEnCentimos, "monedas"));
        saldoEnCentimos = 0;
    }

    public void cancelarOperacion() {
        System.out.println("  Pulsa CANCELAR");
        int importeDevuelto = saldoEnCentimos;
        String monedasDevueltas = Formato.formatearMonedas(monedasInsertadas);
        saldoEnCentimos = 0;
        System.out.println("  Devuelve " + Formato.formatearEuros(importeDevuelto) + ": " + monedasDevueltas);
    }

    public void pagarConTarjeta(int codigo, Tarjeta tarjeta) {
        System.out.println("  Pulsa " + codigo + " y acerca la tarjeta");
        Canal canalElegido = buscarCanal(codigo);
        if (canalElegido == null || canalElegido.estaAgotado()) {
            System.out.println("  Código inexistente o canal agotado: no se cobra nada.");
            return;
        }
        System.out.println("  Datáfono: " + Datafono.ESPERANDO + "...");
        String estadoPago = datafono.cobrar(tarjeta, canalElegido.getPrecioEnCentimos());
        System.out.println("  Datáfono: " + estadoPago);
        if (estadoPago.equals(Datafono.APROBADO)) {
            System.out.println("  Dispensa: " + canalElegido.dispensarUnidad() + " (no se mueve ninguna moneda)");
            historialVentas.insertarAlFinal(new Venta(codigo, canalElegido.getNombreProducto(),
                    canalElegido.getPrecioEnCentimos(), "tarjeta"));
        } else {
            System.out.println("  No se dispensa nada y no se cobra.");
        }
    }

    private Canal buscarCanal(int codigoBuscado) {
        for (int posicionCanal = 0; posicionCanal < canales.contarElementos(); posicionCanal++) {
            Canal canalActual = canales.obtenerEnPosicion(posicionCanal);
            if (canalActual.tieneCodigo(codigoBuscado)) {
                return canalActual;
            }
        }
        return null;
    }

    private int[] contarInsertadasPorValor() {
        int[] insertadasPorValor = new int[Monedero.VALORES_ADMITIDOS.length];
        Pila<Integer> pilaAuxiliar = new Pila<>();
        while (!monedasInsertadas.estaVacia()) {
            int valorMoneda = monedasInsertadas.desapilar();
            insertadasPorValor[Monedero.buscarIndiceDeValor(valorMoneda)]++;
            pilaAuxiliar.apilar(valorMoneda);
        }
        while (!pilaAuxiliar.estaVacia()) {
            monedasInsertadas.apilar(pilaAuxiliar.desapilar());
        }
        return insertadasPorValor;
    }

    private void guardarInsertadasEnMonedero() {
        while (!monedasInsertadas.estaVacia()) {
            int valorMoneda = monedasInsertadas.desapilar();
            boolean haEntradoEnTubo = monedero.guardarMoneda(valorMoneda);
            if (!haEntradoEnTubo) {
                System.out.println("  Tubo de " + Formato.formatearEuros(valorMoneda)
                        + " lleno: la moneda cae al cajón (no sirve para cambio).");
            }
        }
    }

    public void mostrarEstado() {
        System.out.println("  Monedero -> " + monedero.describirEstado());
    }

    public void mostrarHistorial() {
        for (int posicionVenta = 0; posicionVenta < historialVentas.contarElementos(); posicionVenta++) {
            System.out.println("  " + (posicionVenta + 1) + ". " + historialVentas.obtenerEnPosicion(posicionVenta));
        }
    }

    public void mostrarMenu() {
        System.out.print(menuCategorias.mostrarMenu());
    }
}
