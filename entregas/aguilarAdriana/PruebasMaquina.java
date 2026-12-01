package entregas.aguilarAdriana;

public class PruebasMaquina {

    public static void main(String[] args) {
        comprobarQueAssertEstaActivo();

        compraConCambio();
        saldoInsuficiente();
        canalAgotado();
        codigoInexistente();
        codigoInexistenteTresVeces();
        sinMonedasParaElCambio();
        tuboDeMonedasLleno();
        cancelarAMitadDeOperacion();
        cancelarSinSaldo();
        monedaNoAceptada();
        unidadesSalenEnOrdenDeReposicion();
        cambioQueFallariaTrasGuardarLasMonedas();

        System.out.println();
        System.out.println("Todas las pruebas han pasado.");
    }

    static void titulo(String texto) {
        System.out.println();
        System.out.println("== " + texto);
    }

    static void compraConCambio() {
        titulo("Compra con cambio: 200 c para el canal 1 (100 c)");
        MaquinaExpendedora maquina = Demo.crearMaquinaDemo();
        maquina.insertarMoneda(200);
        maquina.seleccionar(1);
        assert maquina.saldo() == 0 : "Tras la compra el saldo debe ser 0";
        assert maquina.unidadesEnCanal(1) == 1 : "Debe quedar 1 unidad en el canal 1";
        assert maquina.monedasEnTubo(50) == 1 : "El cambio (100 c) sale con dos de 50 c";
        assert maquina.monedasEnTubo(200) == 1 : "La moneda de 200 c pasa a su tubo";
    }

    static void saldoInsuficiente() {
        titulo("Saldo insuficiente: se espera a más monedas");
        MaquinaExpendedora maquina = Demo.crearMaquinaDemo();
        maquina.insertarMoneda(50);
        maquina.seleccionar(1);
        assert maquina.saldo() == 50 : "El saldo se conserva";
        assert maquina.unidadesEnCanal(1) == 2 : "No sale ninguna unidad";
        maquina.insertarMoneda(50);
        maquina.seleccionar(1);
        assert maquina.saldo() == 0 : "Con más monedas la compra se hace";
        assert maquina.unidadesEnCanal(1) == 1 : "Sale una unidad";
    }

    static void canalAgotado() {
        titulo("Canal agotado: se devuelve el dinero");
        MaquinaExpendedora maquina = Demo.crearMaquinaDemo();
        maquina.insertarMoneda(100);
        maquina.insertarMoneda(20);
        maquina.seleccionar(3);
        assert maquina.saldo() == 0 : "El dinero se devuelve";
        assert maquina.monedasEnTubo(100) == 0 : "Las monedas no pasan a los tubos";
    }

    static void codigoInexistente() {
        titulo("Código inexistente: el saldo se conserva y acertar reinicia los intentos");
        MaquinaExpendedora maquina = Demo.crearMaquinaDemo();
        maquina.insertarMoneda(100);
        maquina.seleccionar(99);
        maquina.seleccionar(98);
        assert maquina.saldo() == 100 : "El saldo se conserva";
        assert maquina.getIntentosFallidos() == 2 : "Van 2 intentos fallidos";
        maquina.seleccionar(1);
        assert maquina.getIntentosFallidos() == 0 : "Acertar reinicia los intentos";
        assert maquina.saldo() == 0 : "La compra se hace";
    }

    static void codigoInexistenteTresVeces() {
        titulo("Código inexistente 3 veces seguidas: se devuelve el dinero");
        MaquinaExpendedora maquina = Demo.crearMaquinaDemo();
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(20);
        maquina.seleccionar(99);
        maquina.seleccionar(99);
        maquina.seleccionar(99);
        assert maquina.saldo() == 0 : "Al 3.er fallo se devuelve el dinero";
        assert maquina.getIntentosFallidos() == 0 : "Los intentos vuelven a 0";
    }

    static void sinMonedasParaElCambio() {
        titulo("Sin monedas para el cambio: se rechaza la venta");
        MaquinaExpendedora maquina = new MaquinaExpendedora(Demo.CAPACIDAD_TUBOS);
        maquina.instalarCanal(1, 100);
        maquina.reponerCanal(1, 2);
        maquina.insertarMoneda(200);
        maquina.seleccionar(1);
        assert maquina.saldo() == 0 : "Se devuelve el dinero";
        assert maquina.unidadesEnCanal(1) == 2 : "No sale ninguna unidad";
        assert maquina.monedasEnTubo(200) == 0 : "La moneda no pasa a su tubo";
    }

    static void tuboDeMonedasLleno() {
        titulo("Tubo de monedas lleno: la moneda va al almacén");
        MaquinaExpendedora maquina = Demo.crearMaquinaDemo();
        maquina.cargarTubo(50, Demo.CAPACIDAD_TUBOS - 3);
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(50);
        maquina.seleccionar(1);
        System.out.println("  Tubo de 50 c: " + maquina.monedasEnTubo(50)
                + " monedas. Almacén: " + maquina.getAlmacen() + " c");
        assert maquina.monedasEnTubo(50) == Demo.CAPACIDAD_TUBOS : "El tubo sigue lleno, no se pasa";
        assert maquina.getAlmacen() == 100 : "Las dos monedas de 50 c van al almacén";
    }

    static void cancelarAMitadDeOperacion() {
        titulo("Cancelar a mitad de operación: se devuelven las mismas monedas");
        MaquinaExpendedora maquina = Demo.crearMaquinaDemo();
        maquina.insertarMoneda(20);
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(10);
        maquina.seleccionar(99);
        maquina.cancelarCompra();
        assert maquina.saldo() == 0 : "Se devuelve todo";
        assert maquina.getIntentosFallidos() == 0 : "Cancelar reinicia los intentos";
        assert maquina.monedasEnTubo(20) == 3 : "Las monedas no tocan los tubos";
    }

    static void cancelarSinSaldo() {
        titulo("Cancelar sin saldo: no se imprime ni se devuelve nada");
        MaquinaExpendedora maquina = Demo.crearMaquinaDemo();
        maquina.cancelarCompra();
        System.out.println("  (la máquina no imprime nada)");
        assert maquina.saldo() == 0 : "El saldo sigue en 0";
    }

    static void monedaNoAceptada() {
        titulo("Moneda no aceptada: se avisa y se devuelve");
        MaquinaExpendedora maquina = Demo.crearMaquinaDemo();
        maquina.insertarMoneda(1);
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(2);
        assert maquina.saldo() == 50 : "Solo cuenta la moneda aceptada";
    }

    static void unidadesSalenEnOrdenDeReposicion() {
        titulo("Unidades FIFO: sale antes la que se repuso antes");
        MaquinaExpendedora maquina = Demo.crearMaquinaDemo();
        maquina.reponerCanal(1, 1);
        maquina.insertarMoneda(100);
        maquina.seleccionar(1);
        maquina.insertarMoneda(100);
        maquina.seleccionar(1);
        assert maquina.unidadesEnCanal(1) == 1 : "Queda la unidad nº 3";
    }

    static void cambioQueFallariaTrasGuardarLasMonedas() {
        titulo("Cambio de 60 c con tres de 20 c y pagando con dos de 50 c");
        MaquinaExpendedora maquina = new MaquinaExpendedora(Demo.CAPACIDAD_TUBOS);
        maquina.instalarCanal(1, 40);
        maquina.reponerCanal(1, 1);
        maquina.cargarTubo(20, 3);
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(50);
        maquina.seleccionar(1);
        assert maquina.monedasEnTubo(20) == 0 : "El cambio sale con las tres de 20 c";
        assert maquina.monedasEnTubo(50) == 2 : "Las de 50 c se guardan después";
    }

    static void comprobarQueAssertEstaActivo() {
        boolean activo = false;
        assert activo = true;
        if (!activo) {
            System.out.println("Redordar: ejecutar para que se comprueben los assert");
        }
    }
}
