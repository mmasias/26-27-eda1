public class MaquinaExpendedora {

    private ListaCanal canales;

    private Pila monedasUsuario;

    private Pila monedas5;
    private Pila monedas10;
    private Pila monedas20;
    private Pila monedas50;
    private Pila monedas100;
    private Pila monedas200;
    private int monedasUsuario5;
    private int monedasUsuario10;
    private int monedasUsuario20;
    private int monedasUsuario50;
    private int monedasUsuario100;
    private int monedasUsuario200;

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
        monedasUsuario5 = 0;
        monedasUsuario10 = 0;
        monedasUsuario20 = 0;
        monedasUsuario50 = 0;
        monedasUsuario100 = 0;
        monedasUsuario200 = 0;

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
        case 5:
            if (monedas5.getCantidad() + monedasUsuario5 < CAPACIDAD_MAXIMA) {
                monedasUsuario.apilar(valor);
                monedasUsuario5++;
                saldo = saldo + valor;
            } else {
                System.out.println("Compartimento de 5 céntimos lleno. Moneda devuelta.");
            }
            break;

        case 10:
            if (monedas10.getCantidad() + monedasUsuario10 < CAPACIDAD_MAXIMA) {
                monedasUsuario.apilar(valor);
                monedasUsuario10++;
                saldo = saldo + valor;
            } else {
                System.out.println("Compartimento de 10 céntimos lleno. Moneda devuelta.");
            }
            break;

        case 20:
            if (monedas20.getCantidad() + monedasUsuario20 < CAPACIDAD_MAXIMA) {
                monedasUsuario.apilar(valor);
                monedasUsuario20++;
                saldo = saldo + valor;
            } else {
                System.out.println("Compartimento de 20 céntimos lleno. Moneda devuelta.");
            }
            break;

        case 50:
            if (monedas50.getCantidad() + monedasUsuario50 < CAPACIDAD_MAXIMA) {
                monedasUsuario.apilar(valor);
                monedasUsuario50++;
                saldo = saldo + valor;
            } else {
                System.out.println("Compartimento de 50 céntimos lleno. Moneda devuelta.");
            }
            break;

        case 100:
            if (monedas100.getCantidad() + monedasUsuario100 < CAPACIDAD_MAXIMA) {
                monedasUsuario.apilar(valor);
                monedasUsuario100++;
                saldo = saldo + valor;
            } else {
                System.out.println("Compartimento de 100 céntimos lleno. Moneda devuelta.");
            }
            break;

        case 200:
            if (monedas200.getCantidad() + monedasUsuario200 < CAPACIDAD_MAXIMA) {
                monedasUsuario.apilar(valor);
                monedasUsuario200++;
                saldo = saldo + valor;
            } else {
                System.out.println("Compartimento de 200 céntimos lleno. Moneda devuelta.");
            }
            break;

        default:
            System.out.println("Moneda no válida.");
            break;
    }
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
        cancelarCompra();
        return false;
    }

    canal.dispensar();

    guardarMonedasUsuario();

    saldo = 0;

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

    monedasUsuario5 = 0;
    monedasUsuario10 = 0;
    monedasUsuario20 = 0;
    monedasUsuario50 = 0;
    monedasUsuario100 = 0;
    monedasUsuario200 = 0;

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
private void guardarMonedasUsuario() {

    for (int i = 0; i < monedasUsuario5; i++) {
        monedas5.apilar(5);
    }

    for (int i = 0; i < monedasUsuario10; i++) {
        monedas10.apilar(10);
    }

    for (int i = 0; i < monedasUsuario20; i++) {
        monedas20.apilar(20);
    }

    for (int i = 0; i < monedasUsuario50; i++) {
        monedas50.apilar(50);
    }

    for (int i = 0; i < monedasUsuario100; i++) {
        monedas100.apilar(100);
    }

    for (int i = 0; i < monedasUsuario200; i++) {
        monedas200.apilar(200);
    }

    while (!monedasUsuario.estaVacia()) {
        monedasUsuario.desapilar();
    }

    monedasUsuario5 = 0;
    monedasUsuario10 = 0;
    monedasUsuario20 = 0;
    monedasUsuario50 = 0;
    monedasUsuario100 = 0;
    monedasUsuario200 = 0;
}


