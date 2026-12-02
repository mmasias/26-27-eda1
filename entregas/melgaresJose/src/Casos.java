public class Casos {
    public static void main(String[] argumentos) {
        casoSaldoInsuficiente();
        casoCanalAgotado();
        casoCodigoInexistente();
        casoSinMonedasCambio();
        casoTuboMonedasLleno();
        casoCancelarMitadOperacion();
    }

    private static void imprimirCabecera(String titulo) {
        System.out.println("\n==================================================");
        System.out.println(titulo);
        System.out.println("==================================================");
    }

    private static void casoSaldoInsuficiente() {
        imprimirCabecera("CASO 1: SALDO INSUFICIENTE");
        System.out.println("Decision: Se rechaza la compra indicando cuanto falta, pero se conserva el saldo.");
        Maquina maquina = new Maquina(10, 3);
        maquina.insertarMoneda(50);
        maquina.comprarProducto("A1");
        maquina.insertarMoneda(50);
        maquina.comprarProducto("A1");
        maquina.recogerBandeja();
    }

    private static void casoCanalAgotado() {
        imprimirCabecera("CASO 2: CANAL AGOTADO");
        System.out.println("Decision: Se imprime aviso de canal agotado, no se dispensa producto y se conserva el saldo.");
        Maquina maquina = new Maquina(10, 1);
        maquina.insertarMoneda(100);
        maquina.comprarProducto("A1");
        maquina.recogerBandeja();
        maquina.insertarMoneda(100);
        maquina.comprarProducto("A1");
        maquina.recogerBandeja();
        maquina.cancelarOperacion();
    }

    private static void casoCodigoInexistente() {
        imprimirCabecera("CASO 3: CODIGO INEXISTENTE");
        System.out.println("Decision: No se pierde el saldo; se avisa del codigo invalido y el dinero sigue disponible.");
        Maquina maquina = new Maquina(10, 3);
        maquina.insertarMoneda(100);
        maquina.comprarProducto("Z9");
        maquina.comprarProducto("A1");
        maquina.recogerBandeja();
    }

    private static void casoSinMonedasCambio() {
        imprimirCabecera("CASO 4: SIN MONEDAS PARA EL CAMBIO");
        System.out.println("Decision: Se rechaza la venta y se devuelve inmediatamente lo insertado.");
        Maquina maquina = new Maquina(10, 3);
        maquina.vaciarTubosCambio();
        maquina.insertarMoneda(200);
        maquina.comprarProducto("A1");
        maquina.mostrarEstadoInterno();
    }

    private static void casoTuboMonedasLleno() {
        imprimirCabecera("CASO 5: TUBO DE MONEDAS LLENO");
        System.out.println("Decision: La moneda sobrante se envia a la caja de recaudacion.");
        Maquina maquina = new Maquina(4, 3);
        maquina.cargarMonedasTubo(100, 2);
        maquina.mostrarEstadoInterno();
        maquina.insertarMoneda(100);
        maquina.comprarProducto("A1");
        maquina.recogerBandeja();
        maquina.mostrarEstadoInterno();
    }

    private static void casoCancelarMitadOperacion() {
        imprimirCabecera("CASO 6: CANCELAR A MITAD DE OPERACION");
        System.out.println("Decision: Se devuelve el saldo con las mismas monedas exactas que se insertaron.");
        Maquina maquina = new Maquina(10, 3);
        maquina.insertarMoneda(100);
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(20);
        maquina.cancelarOperacion();
        maquina.mostrarEstadoInterno();
    }
}
