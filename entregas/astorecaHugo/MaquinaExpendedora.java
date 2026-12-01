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
    canal.dispensar();

    saldo = saldo - canal.getPrecio();

    return true;
}

public boolean devolverCambio(int cambio) {
    

    while (cambio >= 200 && !monedas200.estaVacia()) {
        monedas200.desapilar();
        cambio = cambio - 200;
    }
    while (cambio >= 100 && !monedas100.estaVacia()) {
        monedas100.desapilar();
        cambio = cambio - 100;
    }
    while (cambio >= 50 && !monedas50.estaVacia()) {
        monedas50.desapilar();
        cambio = cambio - 50;
    }
    while (cambio >= 20 && !monedas20.estaVacia()) {
        monedas20.desapilar();
        cambio = cambio - 20;
    }
    while (cambio >= 10 && !monedas10.estaVacia()) {
        monedas10.desapilar();
        cambio = cambio - 10;
    }
    while (cambio >= 5 && !monedas5.estaVacia()) {
        monedas5.desapilar();
        cambio = cambio - 5;
    }

    return cambio == 0;
}
}

