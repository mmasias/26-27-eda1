package entregas;

public class CasosExtensiones {
    private CasosExtensiones() {
    }

    public static void ejecutarTodos() {
        pagoConTarjetaEHistorial();
    }

    private static void pagoConTarjetaEHistorial() {
        Pantalla.titulo("Extensiones 1 y 2. Pago con tarjeta e historial de ventas");
        Maquina maquina = MaquinaDeLaMenos2.crear();
        maquina.cargarTubo(10, 5);
        maquina.reponer(23, 3, 1);
        maquina.reponer(51, 2, 1);
        maquina.pagarConTarjeta(51, new Datafono(EstadoPago.APROBADO));
        maquina.pagarConTarjeta(51, new Datafono(EstadoPago.RECHAZADO));
        maquina.pagarConTarjeta(51, new Datafono(EstadoPago.TIEMPO_AGOTADO));
        maquina.insertarMoneda(100);
        maquina.pagarConTarjeta(23, new Datafono(EstadoPago.APROBADO));
        maquina.seleccionar(23);
        maquina.pagarConTarjeta(51, new Datafono(EstadoPago.APROBADO));
        maquina.pagarConTarjeta(51, new Datafono(EstadoPago.APROBADO));
        System.out.println("   -- historial --");
        maquina.imprimirHistorial();
    }
}