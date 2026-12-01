package entregas.garcíaJacobo;

public class MaquinaExpendedora {

    private ListaCanales canales;
    private Pila monedasUsuario;
    private Pila monedas5;
    private Pila monedas10;
    private Pila monedas20;
    private Pila monedas50;
    private Pila monedas100;
    private Pila monedas200;
    private int saldo;
    private final int CAPACIDAD_MAXIMA = 10;

    public MaquinaExpendedora() {
        canales = new ListaCanales();
        monedasUsuario = new Pila();
        monedas5 = new Pila(CAPACIDAD_MAXIMA);
        monedas10 = new Pila(CAPACIDAD_MAXIMA);
        monedas20 = new Pila(CAPACIDAD_MAXIMA);
        monedas50 = new Pila(CAPACIDAD_MAXIMA);
        monedas100 = new Pila(CAPACIDAD_MAXIMA);
        monedas200 = new Pila(CAPACIDAD_MAXIMA);
        saldo = 0;
    }

    public void insertarMoneda(int valor) {
        switch (valor) {
            case 5, 10, 20, 50, 100, 200 -> {
                monedasUsuario.apilar(valor);
                saldo = saldo + valor;
            }
            default -> {
                return;
            }
        }

    }

    public int reponerMonedas(int valor, int cantidad) {
        assert cantidad > 0;
        switch (valor) {
            case 5 -> {
                return introducirMonedas(monedas5, valor, cantidad);
            }
            case 10 -> {
                return introducirMonedas(monedas10, valor, cantidad);
            }
            case 20 -> {
                return introducirMonedas(monedas20, valor, cantidad);
            }
            case 50 -> {
                return introducirMonedas(monedas50, valor, cantidad);
            }
            case 100 -> {
                return introducirMonedas(monedas100, valor, cantidad);
            }
            case 200 -> {
                return introducirMonedas(monedas200, valor, cantidad);
            }
            default -> {
                return cantidad;
            }
        }
    }

    private int introducirMonedas(Pila pila, int valor, int cantidad) {
        int rechazadas = 0;

        for (int i = 0; i < cantidad; i++) {
            if (!pila.estaLlena()) {
                pila.apilar(valor);
            } else {
                rechazadas++;
            }
        }

        return rechazadas;
    }

    public boolean tieneCambio(int cambio) {
        int disponibles200 = monedas200.getCantidad();
        int disponibles100 = monedas100.getCantidad();
        int disponibles50 = monedas50.getCantidad();
        int disponibles20 = monedas20.getCantidad();
        int disponibles10 = monedas10.getCantidad();
        int disponibles5 = monedas5.getCantidad();
        for (int m200 = 0; m200 <= disponibles200; m200++) {
            for (int m100 = 0; m100 <= disponibles100; m100++) {
                for (int m50 = 0; m50 <= disponibles50; m50++) {
                    for (int m20 = 0; m20 <= disponibles20; m20++) {
                        for (int m10 = 0; m10 <= disponibles10; m10++) {
                            for (int m5 = 0; m5 <= disponibles5; m5++) {

                                int total = m200 * 200 + m100 * 100 + m50 * 50 + m20 * 20 + m10 * 10 + m5 * 5;

                                if (cambio == total) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }

        return false;
    }

}
