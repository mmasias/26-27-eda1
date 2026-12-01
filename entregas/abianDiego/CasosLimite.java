public class CasosLimite {

    public static void main(String[] args) {
        Expendedora expendedora = new Expendedora(10);
        Canal agua = new Canal(33, "Agua", 100);
        agua.reponer(1, 2);
        agua.reponer(2, 2);
        expendedora.montarCanal(agua);
        expendedora.montarCanal(new Canal(12, "Chocolatina", 90));
        expendedora.rellenarTubo(100, 5);
        expendedora.rellenarTubo(50, 5);
        expendedora.rellenarTubo(20, 5);
        expendedora.rellenarTubo(10, 5);

        caso("Venta normal: lo repuesto el dia 1 sale antes que lo del dia 2");
        expendedora.meterMoneda(200);
        expendedora.pulsarCodigo(33);
        expendedora.meterMoneda(100);
        expendedora.pulsarCodigo(33);
        expendedora.meterMoneda(100);
        expendedora.pulsarCodigo(33);

        caso("Saldo insuficiente");
        expendedora.meterMoneda(50);
        expendedora.pulsarCodigo(33);
        expendedora.meterMoneda(50);
        expendedora.pulsarCodigo(33);

        caso("Canal agotado");
        expendedora.meterMoneda(100);
        expendedora.pulsarCodigo(12);
        expendedora.pulsarCancelar();

        caso("Codigo inexistente");
        expendedora.meterMoneda(50);
        expendedora.pulsarCodigo(99);
        expendedora.pulsarCancelar();

        caso("Cancelar a mitad de operacion");
        expendedora.meterMoneda(50);
        expendedora.meterMoneda(20);
        expendedora.meterMoneda(1);
        expendedora.meterMoneda(100);
        expendedora.pulsarCancelar();

        caso("Sin monedas para el cambio");
        Expendedora sinCambio = new Expendedora(10);
        Canal zumo = new Canal(21, "Zumo", 100);
        zumo.reponer(1, 5);
        sinCambio.montarCanal(zumo);
        sinCambio.meterMoneda(200);
        sinCambio.pulsarCodigo(21);

        caso("Tubo de monedas lleno");
        Expendedora tuboLleno = new Expendedora(3);
        Canal bocadillo = new Canal(50, "Bocadillo", 200);
        bocadillo.reponer(1, 5);
        tuboLleno.montarCanal(bocadillo);
        tuboLleno.rellenarTubo(200, 3);
        tuboLleno.meterMoneda(200);
        tuboLleno.pulsarCodigo(50);

        caso("2Think: hay que devolver 80 y hay cuatro de 20, pero se empieza por la de 50");
        Expendedora pocasMonedas = new Expendedora(10);
        Canal cafe = new Canal(70, "Cafe", 120);
        cafe.reponer(1, 5);
        pocasMonedas.montarCanal(cafe);
        pocasMonedas.rellenarTubo(50, 1);
        pocasMonedas.rellenarTubo(20, 4);
        pocasMonedas.meterMoneda(200);
        pocasMonedas.pulsarCodigo(70);
    }

    private static void caso(String nombre) {
        System.out.println();
        System.out.println("--- " + nombre + " ---");
    }
}
