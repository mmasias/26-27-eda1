public class Principal {

    public static void main(String[] argumentos) {
        probarCasosLimiteFaseCuatro();
        probarExtensionMenuCategorias();
        probarExtensionTarjetaYHistorial();
    }

    private static MaquinaExpendedora crearMaquinaCompleta(int capacidadPorTubo) {
        MaquinaExpendedora maquinaExpendedora = new MaquinaExpendedora(capacidadPorTubo);

        maquinaExpendedora.cargarMonedasEnTubo(200, 2);
        maquinaExpendedora.cargarMonedasEnTubo(100, 3);
        maquinaExpendedora.cargarMonedasEnTubo(50, 4);
        maquinaExpendedora.cargarMonedasEnTubo(20, 4);
        maquinaExpendedora.cargarMonedasEnTubo(10, 4);
        maquinaExpendedora.cargarMonedasEnTubo(5, 4);

        maquinaExpendedora.registrarCanal(11, "Agua Mineral", 100, 3);
        maquinaExpendedora.registrarCanal(12, "Zumo Naranja", 150, 0);
        maquinaExpendedora.registrarCanal(14, "Galletas", 120, 2);
        maquinaExpendedora.registrarCanal(16, "Refresco Cola", 150, 2);
        maquinaExpendedora.registrarCanal(23, "Patatas Fritas", 140, 2);
        maquinaExpendedora.registrarCanal(31, "Cafe Solo", 110, 2);
        maquinaExpendedora.registrarCanal(60, "Chicles Menta", 75, 4);

        configurarMenuCategorias(maquinaExpendedora);
        return maquinaExpendedora;
    }

    private static void configurarMenuCategorias(MaquinaExpendedora maquinaExpendedora) {
        CategoriaMenu categoriaPrincipal = new CategoriaMenu("Menu Principal");
        CategoriaMenu categoriaBebidas = new CategoriaMenu("Bebidas");
        CategoriaMenu categoriaSnacks = new CategoriaMenu("Snacks");

        CategoriaMenu categoriaBebidasFrias = new CategoriaMenu("Bebidas Frias");
        categoriaBebidasFrias.agregarCodigoCanal(11);
        categoriaBebidasFrias.agregarCodigoCanal(12);
        categoriaBebidasFrias.agregarCodigoCanal(16);

        CategoriaMenu categoriaBebidasCalientes = new CategoriaMenu("Bebidas Calientes");
        categoriaBebidasCalientes.agregarCodigoCanal(31);

        CategoriaMenu categoriaSalados = new CategoriaMenu("Salados");
        categoriaSalados.agregarCodigoCanal(23);

        CategoriaMenu categoriaDulces = new CategoriaMenu("Dulces");
        categoriaDulces.agregarCodigoCanal(14);
        categoriaDulces.agregarCodigoCanal(60);

        NodoArbol nodoRaiz = new NodoArbol(categoriaPrincipal);
        NodoArbol nodoBebidas = new NodoArbol(categoriaBebidas);
        NodoArbol nodoSnacks = new NodoArbol(categoriaSnacks);
        NodoArbol nodoBebidasFrias = new NodoArbol(categoriaBebidasFrias);
        NodoArbol nodoBebidasCalientes = new NodoArbol(categoriaBebidasCalientes);
        NodoArbol nodoSalados = new NodoArbol(categoriaSalados);
        NodoArbol nodoDulces = new NodoArbol(categoriaDulces);

        nodoBebidas.establecerIzquierdo(nodoBebidasFrias);
        nodoBebidas.establecerDerecho(nodoBebidasCalientes);
        nodoSnacks.establecerIzquierdo(nodoSalados);
        nodoSnacks.establecerDerecho(nodoDulces);
        nodoRaiz.establecerIzquierdo(nodoBebidas);
        nodoRaiz.establecerDerecho(nodoSnacks);

        ArbolBinario arbolCategorias = new ArbolBinario();
        arbolCategorias.establecerRaiz(nodoRaiz);
        maquinaExpendedora.establecerMenuCategorias(arbolCategorias);
    }

    private static void marcarCodigo(MaquinaExpendedora maquinaExpendedora, int primerDigito, int segundoDigito) {
        TecladoCodigo teclado = maquinaExpendedora.obtenerTeclado();
        teclado.limpiar();
        teclado.pulsarDigito(primerDigito);
        teclado.pulsarDigito(segundoDigito);
    }

    private static void imprimirCabecera(String titulo) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println(titulo);
        System.out.println("==================================================");
    }

    private static void probarCasosLimiteFaseCuatro() {
        imprimirCabecera("FASE 4: CASOS LIMITE EN EFECTIVO");
        MaquinaExpendedora maquinaExpendedora = crearMaquinaCompleta(10);

        maquinaExpendedora.insertarMoneda(50);
        marcarCodigo(maquinaExpendedora, 1, 1);
        maquinaExpendedora.confirmarCompra();
        maquinaExpendedora.cancelarOperacion();

        maquinaExpendedora.insertarMoneda(100);
        maquinaExpendedora.insertarMoneda(50);
        marcarCodigo(maquinaExpendedora, 1, 2);
        maquinaExpendedora.confirmarCompra();

        maquinaExpendedora.insertarMoneda(100);
        marcarCodigo(maquinaExpendedora, 1, 3);
        maquinaExpendedora.confirmarCompra();

        MaquinaExpendedora maquinaSinCambio = new MaquinaExpendedora(10);
        maquinaSinCambio.registrarCanal(14, "Galletas", 120, 2);
        maquinaSinCambio.insertarMoneda(200);
        marcarCodigo(maquinaSinCambio, 1, 4);
        maquinaSinCambio.confirmarCompra();

        MaquinaExpendedora maquinaTuboPequeno = new MaquinaExpendedora(2);
        maquinaTuboPequeno.cargarMonedasEnTubo(50, 2);
        maquinaTuboPequeno.insertarMoneda(50);
        System.out.println("Monedas en caja de exceso: " + maquinaTuboPequeno.obtenerCantidadEnCajaExceso());

        maquinaExpendedora.activarFalloMecanicoSimulado();
        maquinaExpendedora.insertarMoneda(200);
        marcarCodigo(maquinaExpendedora, 1, 6);
        maquinaExpendedora.confirmarCompra();
    }

    private static void probarExtensionMenuCategorias() {
        imprimirCabecera("FASE 5 - EXTENSION 3: MENU POR CATEGORIAS (ARBOL BINARIO)");
        MaquinaExpendedora maquinaExpendedora = crearMaquinaCompleta(10);
        maquinaExpendedora.mostrarMenuPreorden();
        maquinaExpendedora.mostrarMenuInorden();
        maquinaExpendedora.mostrarMenuPostorden();
    }

    private static void probarExtensionTarjetaYHistorial() {
        imprimirCabecera("FASE 5 - EXTENSIONES 1 Y 2: PAGO CON TARJETA E HISTORIAL");
        MaquinaExpendedora maquinaExpendedora = crearMaquinaCompleta(10);

        System.out.println("[Compra 1: Efectivo exitoso]");
        maquinaExpendedora.insertarMoneda(200);
        marcarCodigo(maquinaExpendedora, 1, 4);
        maquinaExpendedora.confirmarCompra();

        System.out.println("[Compra 2: Tarjeta con doble confirmacion erronea]");
        marcarCodigo(maquinaExpendedora, 2, 3);
        if (maquinaExpendedora.iniciarPagoConTarjeta()) {
            marcarCodigo(maquinaExpendedora, 2, 4);
            maquinaExpendedora.confirmarPagoConTarjeta(PagoTarjeta.ESTADO_APROBADO);
        }

        System.out.println("[Compra 3: Tarjeta rechazada]");
        marcarCodigo(maquinaExpendedora, 2, 3);
        if (maquinaExpendedora.iniciarPagoConTarjeta()) {
            marcarCodigo(maquinaExpendedora, 2, 3);
            maquinaExpendedora.confirmarPagoConTarjeta(PagoTarjeta.ESTADO_RECHAZADO);
        }

        System.out.println("[Compra 4: Tarjeta tiempo agotado]");
        marcarCodigo(maquinaExpendedora, 3, 1);
        if (maquinaExpendedora.iniciarPagoConTarjeta()) {
            marcarCodigo(maquinaExpendedora, 3, 1);
            maquinaExpendedora.confirmarPagoConTarjeta(PagoTarjeta.ESTADO_TIEMPO_AGOTADO);
        }

        System.out.println("[Compra 5: Tarjeta aprobada con atasco mecanico]");
        maquinaExpendedora.activarFalloMecanicoSimulado();
        marcarCodigo(maquinaExpendedora, 1, 6);
        if (maquinaExpendedora.iniciarPagoConTarjeta()) {
            marcarCodigo(maquinaExpendedora, 1, 6);
            maquinaExpendedora.confirmarPagoConTarjeta(PagoTarjeta.ESTADO_APROBADO);
        }

        System.out.println("[Compra 6: Tarjeta aprobada exitosa]");
        marcarCodigo(maquinaExpendedora, 1, 6);
        if (maquinaExpendedora.iniciarPagoConTarjeta()) {
            marcarCodigo(maquinaExpendedora, 1, 6);
            maquinaExpendedora.confirmarPagoConTarjeta(PagoTarjeta.ESTADO_APROBADO);
        }

        System.out.println("[Compra 7: Tarjeta aprobada exitosa en canal 60]");
        marcarCodigo(maquinaExpendedora, 6, 0);
        if (maquinaExpendedora.iniciarPagoConTarjeta()) {
            marcarCodigo(maquinaExpendedora, 6, 0);
            maquinaExpendedora.confirmarPagoConTarjeta(PagoTarjeta.ESTADO_APROBADO);
        }

        System.out.println();
        maquinaExpendedora.imprimirHistorialVentas();
    }
}