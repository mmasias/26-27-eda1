public class Principal {

    public static void main(String[] argumentos) {
        probarCompraExitosaYReposicion();
        probarSaldoInsuficiente();
        probarCanalAgotado();
        probarCodigoInexistente();
        probarSinMonedasParaCambio();
        probarTuboDeMonedasLleno();
        probarCancelarMitadDeOperacion();
        probarFalloMecanicoAlDispensar();
        probarContraejemploAlgoritmoVorazCambio();
    }

    private static MaquinaExpendedora crearMaquinaBase(int capacidadPorTubo) {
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

        return maquinaExpendedora;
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

    private static void probarCompraExitosaYReposicion() {
        imprimirCabecera("CASO 0: COMPRA EXITOSA Y REPOSICION EN PILA");
        MaquinaExpendedora maquinaExpendedora = crearMaquinaBase(10);
        maquinaExpendedora.insertarMoneda(200);
        marcarCodigo(maquinaExpendedora, 1, 4);
        maquinaExpendedora.confirmarCompra();
        System.out.println("Saldo final: " + maquinaExpendedora.obtenerSaldoInsertadoEnCentimos());
        Canal canalGalletas = maquinaExpendedora.buscarCanal(14);
        System.out.println("Unidades restantes canal 14: " + canalGalletas.obtenerCantidadUnidades());
        canalGalletas.reponerUnidades(2);
        System.out.println("Unidades tras reponer canal 14: " + canalGalletas.obtenerCantidadUnidades());
    }

    private static void probarSaldoInsuficiente() {
        imprimirCabecera("CASO 1: SALDO INSUFICIENTE");
        MaquinaExpendedora maquinaExpendedora = crearMaquinaBase(10);
        maquinaExpendedora.insertarMoneda(50);
        marcarCodigo(maquinaExpendedora, 1, 1);
        maquinaExpendedora.confirmarCompra();
        System.out.println("Saldo conservado para completar o cancelar: " + maquinaExpendedora.obtenerSaldoInsertadoEnCentimos());
        System.out.println("Unidades intactas en canal 11: " + maquinaExpendedora.buscarCanal(11).obtenerCantidadUnidades());
    }

    private static void probarCanalAgotado() {
        imprimirCabecera("CASO 2: CANAL AGOTADO");
        MaquinaExpendedora maquinaExpendedora = crearMaquinaBase(10);
        maquinaExpendedora.insertarMoneda(100);
        maquinaExpendedora.insertarMoneda(50);
        marcarCodigo(maquinaExpendedora, 1, 2);
        maquinaExpendedora.confirmarCompra();
        System.out.println("Saldo tras devolucion: " + maquinaExpendedora.obtenerSaldoInsertadoEnCentimos());
    }

    private static void probarCodigoInexistente() {
        imprimirCabecera("CASO 3: CODIGO INEXISTENTE (HUECO 13)");
        MaquinaExpendedora maquinaExpendedora = crearMaquinaBase(10);
        maquinaExpendedora.insertarMoneda(100);
        marcarCodigo(maquinaExpendedora, 1, 3);
        maquinaExpendedora.confirmarCompra();
        System.out.println("Saldo tras devolucion: " + maquinaExpendedora.obtenerSaldoInsertadoEnCentimos());
    }

    private static void probarSinMonedasParaCambio() {
        imprimirCabecera("CASO 4: SIN MONEDAS PARA EL CAMBIO");
        MaquinaExpendedora maquinaExpendedora = new MaquinaExpendedora(10);
        maquinaExpendedora.registrarCanal(14, "Galletas", 120, 2);
        maquinaExpendedora.insertarMoneda(200);
        marcarCodigo(maquinaExpendedora, 1, 4);
        maquinaExpendedora.confirmarCompra();
        System.out.println("Saldo tras devolucion: " + maquinaExpendedora.obtenerSaldoInsertadoEnCentimos());
        System.out.println("Unidades sin consumir en canal 14: " + maquinaExpendedora.buscarCanal(14).obtenerCantidadUnidades());
    }

    private static void probarTuboDeMonedasLleno() {
        imprimirCabecera("CASO 5: TUBO DE MONEDAS LLENO Y CAJA DE EXCESO");
        MaquinaExpendedora maquinaExpendedora = new MaquinaExpendedora(3);
        maquinaExpendedora.cargarMonedasEnTubo(50, 3);
        TuboMonedas tuboCincuenta = maquinaExpendedora.buscarTuboPorValor(50);
        System.out.println("Tubo de 50 lleno: " + tuboCincuenta.estaLleno());
        System.out.println("Cantidad en tubo de 50: " + tuboCincuenta.obtenerCantidad());
        System.out.println("Caja de exceso antes: " + maquinaExpendedora.obtenerCantidadEnCajaExceso());
        maquinaExpendedora.insertarMoneda(50);
        System.out.println("Cantidad en tubo de 50 despues: " + tuboCincuenta.obtenerCantidad());
        System.out.println("Caja de exceso despues: " + maquinaExpendedora.obtenerCantidadEnCajaExceso());
    }

    private static void probarCancelarMitadDeOperacion() {
        imprimirCabecera("CASO 6: CANCELAR A MITAD DE OPERACION");
        MaquinaExpendedora maquinaExpendedora = crearMaquinaBase(10);
        maquinaExpendedora.insertarMoneda(100);
        maquinaExpendedora.insertarMoneda(20);
        TecladoCodigo teclado = maquinaExpendedora.obtenerTeclado();
        teclado.pulsarDigito(1);
        teclado.pulsarDigito(9);
        teclado.borrarUltimoDigito();
        teclado.pulsarDigito(6);
        maquinaExpendedora.cancelarOperacion();
        System.out.println("Saldo despues de cancelar: " + maquinaExpendedora.obtenerSaldoInsertadoEnCentimos());
        System.out.println("Teclado completo despues de cancelar: " + teclado.estaCompleto());
    }

    private static void probarFalloMecanicoAlDispensar() {
        imprimirCabecera("CASO 7: ATASCO O FALLO MECANICO AL DISPENSAR");
        MaquinaExpendedora maquinaExpendedora = crearMaquinaBase(10);
        maquinaExpendedora.activarFalloMecanicoSimulado();
        maquinaExpendedora.insertarMoneda(200);
        marcarCodigo(maquinaExpendedora, 1, 6);
        maquinaExpendedora.confirmarCompra();
        System.out.println("Saldo tras fallo mecanico: " + maquinaExpendedora.obtenerSaldoInsertadoEnCentimos());
        System.out.println("Unidades sin consumir en canal 16: " + maquinaExpendedora.buscarCanal(16).obtenerCantidadUnidades());
    }

    private static void probarContraejemploAlgoritmoVorazCambio() {
        imprimirCabecera("CASO EXTRA 2THINK: FALLO DEL VORAZ CON 60 CENTIMOS (1x50 + 3x20)");
        MaquinaExpendedora maquinaExpendedora = new MaquinaExpendedora(10);
        maquinaExpendedora.cargarMonedasEnTubo(50, 1);
        maquinaExpendedora.cargarMonedasEnTubo(20, 3);
        maquinaExpendedora.registrarCanal(23, "Patatas Fritas", 140, 2);
        maquinaExpendedora.insertarMoneda(200);
        marcarCodigo(maquinaExpendedora, 2, 3);
        maquinaExpendedora.confirmarCompra();
        System.out.println("Saldo tras devolucion: " + maquinaExpendedora.obtenerSaldoInsertadoEnCentimos());
    }
}