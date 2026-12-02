public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        pruebaVentaYOrdenFIFO();
        pruebaSaldoInsuficiente();
        pruebaCanalAgotado();
        pruebaCodigoInexistente();
        pruebaSinCambio();
        pruebaTuboLleno();
        pruebaCancelar();
        pruebaCambioNoVoraz();
        System.out.println("\nTodas las comprobaciones han terminado correctamente.");
    }

    private static void pruebaVentaYOrdenFIFO() {
        encabezado("Venta, cambio y orden FIFO de reposición");
        Producto producto = new Producto("Agua", 150);
        Canal canal = new Canal("33", producto);
        Producto loteAntiguo = new Producto("Agua", 150);
        Producto loteNuevo = new Producto("Agua", 150);
        canal.reponer(loteAntiguo);
        canal.reponer(loteNuevo);
        comprobar(canal.vender() == loteAntiguo && canal.vender() == loteNuevo,
                "sale primero la unidad repuesta antes");

        MaquinaExpendedora maquina = maquinaConCanal("33", "Agua", 150, 2);
        maquina.cargarMonedas(Moneda.CINCUENTA_CENTIMOS, 1);
        System.out.println(maquina.insertarMoneda(Moneda.DOS_EUROS));
        String resultado = maquina.seleccionar("33");
        System.out.println(resultado);
        comprobar(resultado.contains("Dispensado: Agua") && resultado.contains("[50 c]"),
                "vende y devuelve 50 c");
    }

    private static void pruebaSaldoInsuficiente() {
        encabezado("Saldo insuficiente");
        MaquinaExpendedora maquina = maquinaConCanal("45", "Zumo", 100, 1);
        System.out.println(maquina.insertarMoneda(Moneda.CINCUENTA_CENTIMOS));
        String resultado = maquina.seleccionar("45");
        System.out.println(resultado);
        comprobar(resultado.contains("inserte más dinero") && maquina.saldoCentimos() == 50,
                "el saldo se conserva y se puede completar el pago");
    }

    private static void pruebaCanalAgotado() {
        encabezado("Canal agotado");
        MaquinaExpendedora maquina = maquinaConCanal("23", "Galletas", 100, 0);
        maquina.insertarMoneda(Moneda.UN_EURO);
        String resultado = maquina.seleccionar("23");
        System.out.println(resultado);
        comprobar(resultado.contains("agotado") && maquina.saldoCentimos() == 100,
                "saldo conservado al seleccionar un canal agotado");
    }

    private static void pruebaCodigoInexistente() {
        encabezado("Código inexistente");
        MaquinaExpendedora maquina = maquinaConCanal("23", "Galletas", 100, 1);
        maquina.insertarMoneda(Moneda.UN_EURO);
        String resultado = maquina.seleccionar("99");
        System.out.println(resultado);
        comprobar(resultado.contains("inexistente") && maquina.saldoCentimos() == 100,
                "saldo conservado ante un código inválido");
    }

    private static void pruebaSinCambio() {
        encabezado("Sin monedas para el cambio");
        MaquinaExpendedora maquina = maquinaConCanal("45", "Zumo", 100, 1);
        maquina.insertarMoneda(Moneda.DOS_EUROS);
        String resultado = maquina.seleccionar("45");
        System.out.println(resultado);
        comprobar(resultado.contains("Sin cambio exacto") && resultado.contains("[2 EUR]")
                        && maquina.saldoCentimos() == 0,
                "rechaza la venta y devuelve el pago");
    }

    private static void pruebaTuboLleno() {
        encabezado("Tubo de monedas lleno");
        MaquinaExpendedora maquina = new MaquinaExpendedora(1);
        maquina.cargarMonedas(Moneda.CINCO_CENTIMOS, 1);
        String resultado = maquina.insertarMoneda(Moneda.CINCO_CENTIMOS);
        System.out.println(resultado);
        comprobar(resultado.contains("rechazada") && maquina.saldoCentimos() == 0,
                "la moneda que no cabe se devuelve y no cuenta como saldo");
    }

    private static void pruebaCancelar() {
        encabezado("Cancelar a mitad de operación");
        MaquinaExpendedora maquina = maquinaConCanal("33", "Agua", 150, 1);
        maquina.insertarMoneda(Moneda.CINCUENTA_CENTIMOS);
        maquina.insertarMoneda(Moneda.VEINTE_CENTIMOS);
        String resultado = maquina.cancelar();
        System.out.println(resultado);
        comprobar(resultado.contains("[20 c, 50 c]") && maquina.saldoCentimos() == 0,
                "devuelve exactamente las monedas insertadas");
    }

    private static void pruebaCambioNoVoraz() {
        encabezado("Cambio exacto: alternativa al método voraz");
        MaquinaExpendedora maquina = maquinaConCanal("45", "Zumo", 140, 1);
        maquina.cargarMonedas(Moneda.CINCUENTA_CENTIMOS, 1);
        maquina.cargarMonedas(Moneda.VEINTE_CENTIMOS, 3);
        maquina.insertarMoneda(Moneda.DOS_EUROS);
        String resultado = maquina.seleccionar("45");
        System.out.println(resultado);
        comprobar(resultado.contains("[20 c, 20 c, 20 c]"),
                "encuentra tres monedas de 20 c cuando usar 50 c bloquearía el cambio");
    }

    private static MaquinaExpendedora maquinaConCanal(String codigo, String nombre,
            int precioCentimos, int unidades) {
        MaquinaExpendedora maquina = new MaquinaExpendedora(10);
        maquina.agregarCanal(codigo, new Producto(nombre, precioCentimos));
        maquina.reponer(codigo, unidades);
        return maquina;
    }

    private static void encabezado(String titulo) {
        System.out.println("\n--- " + titulo + " ---");
    }

    private static void comprobar(boolean condicion, String descripcion) {
        if (!condicion) {
            throw new AssertionError("Fallo: " + descripcion);
        }
        System.out.println("Comprobación correcta: " + descripcion + ".");
    }
}
