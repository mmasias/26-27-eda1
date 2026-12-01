public class MaquinaExpendedora {

    private ListaCanal canales;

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
        canales = new ListaCanal();

        monedasUsuario = new Pila();

        monedas5 = new Pila(CAPACIDAD_MAXIMA);
        monedas10 = new Pila(CAPACIDAD_MAXIMA);
        monedas20 = new Pila(CAPACIDAD_MAXIMA);
        monedas50 = new Pila(CAPACIDAD_MAXIMA);
        monedas100 = new Pila(CAPACIDAD_MAXIMA);
        monedas200 = new Pila(CAPACIDAD_MAXIMA);

        saldo = 0;
    }

    public void agregarCanal(Canal canal) {
        canales.insertar(canal);
    }

    public Canal buscarCanal(int codigo) {
        return canales.buscar(codigo);
    }

    public void insertarMoneda(int valor) {
        switch (valor) {
            case 5, 10, 20, 50, 100, 200:
                monedasUsuario.apilar(valor);
                saldo = saldo + valor;
                break;

            default:
                break;
        }
    }

    public int getSaldo() {
        return saldo;
    }

    public int reponerMonedas(int valor, int cantidad) {
        assert cantidad > 0;

        switch (valor) {
            case 5:
                return introducirMonedas(monedas5, valor, cantidad);
            case 10:
                return introducirMonedas(monedas10, valor, cantidad);
            case 20:
                return introducirMonedas(monedas20, valor, cantidad);
            case 50:
                return introducirMonedas(monedas50, valor, cantidad);
            case 100:
                return introducirMonedas(monedas100, valor, cantidad);
            case 200:
                return introducirMonedas(monedas200, valor, cantidad);
            default:
                return cantidad;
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
        int total = monedas5.getCantidad() * 5
                  + monedas10.getCantidad() * 10
                  + monedas20.getCantidad() * 20
                  + monedas50.getCantidad() * 50
                  + monedas100.getCantidad() * 100
                  + monedas200.getCantidad() * 200;

        return total >= cambio;
    }
    public boolean comprar(int codigo) {

    Canal canal = buscarCanal(codigo);

    if (canal == null) {
        return false;
    }

    if (canal.estaAgotado()) {
        return false;
    }

    if (saldo < canal.getPrecio()) {
        return false;
    }

    int cambio = saldo - canal.getPrecio();

    if (!devolverCambio(cambio)) {
        return false;
    }

    canal.dispensar();

    saldo = 0;

    monedasUsuario = new Pila();

    return true;
}



public boolean devolverCambio(int cambio) {

    int cantidad200 = 0;
    int cantidad100 = 0;
    int cantidad50 = 0;
    int cantidad20 = 0;
    int cantidad10 = 0;
    int cantidad5 = 0;

    boolean encontrado = false;

    for (int a = 0; a <= monedas200.getCantidad() && !encontrado; a++) {
        for (int b = 0; b <= monedas100.getCantidad() && !encontrado; b++) {
            for (int c = 0; c <= monedas50.getCantidad() && !encontrado; c++) {
                for (int d = 0; d <= monedas20.getCantidad() && !encontrado; d++) {
                    for (int e = 0; e <= monedas10.getCantidad() && !encontrado; e++) {
                        for (int f = 0; f <= monedas5.getCantidad() && !encontrado; f++) {

                            int total = a * 200 + b * 100 + c * 50
                                      + d * 20 + e * 10 + f * 5;

                            if (total == cambio) {
                                cantidad200 = a;
                                cantidad100 = b;
                                cantidad50 = c;
                                cantidad20 = d;
                                cantidad10 = e;
                                cantidad5 = f;

                                encontrado = true;
                            }
                        }
                    }
                }
            }
        }
    }

    if (!encontrado) {
        return false;
    }

    for (int i = 0; i < cantidad200; i++) {
        monedas200.desapilar();
    }

    for (int i = 0; i < cantidad100; i++) {
        monedas100.desapilar();
    }

    for (int i = 0; i < cantidad50; i++) {
        monedas50.desapilar();
    }

    for (int i = 0; i < cantidad20; i++) {
        monedas20.desapilar();
    }

    for (int i = 0; i < cantidad10; i++) {
        monedas10.desapilar();
    }

    for (int i = 0; i < cantidad5; i++) {
        monedas5.desapilar();
    }

    return true;
}

public void cancelarCompra() {

    while (!monedasUsuario.estaVacia()) {
        int moneda = monedasUsuario.desapilar();
        System.out.println("Moneda devuelta: " + moneda + " céntimos");
    }

    saldo = 0;
}
private boolean puedeDevolverCambio(int cambio) {

    for (int a = 0; a <= monedas200.getCantidad(); a++) {
        for (int b = 0; b <= monedas100.getCantidad(); b++) {
            for (int c = 0; c <= monedas50.getCantidad(); c++) {
                for (int d = 0; d <= monedas20.getCantidad(); d++) {
                    for (int e = 0; e <= monedas10.getCantidad(); e++) {
                        for (int f = 0; f <= monedas5.getCantidad(); f++) {

                            int total = a * 200 + b * 100 + c * 50
                                      + d * 20 + e * 10 + f * 5;

                            if (total == cambio) {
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

