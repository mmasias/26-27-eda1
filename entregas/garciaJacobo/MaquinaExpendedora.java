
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
    private int devolver200;
    private int devolver100;
    private int devolver50;
    private int devolver20;
    private int devolver10;
    private int devolver5;
    private final int CAPACIDAD_MAXIMA = 10;
    private Console console;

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
        console = new Console();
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
                                    devolver200 = m200;
                                    devolver100 = m100;
                                    devolver50 = m50;
                                    devolver20 = m20;
                                    devolver10 = m10;
                                    devolver5 = m5;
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

    private void devolverCambio() {
        extraerMonedas(monedas200, devolver200, 200);
        extraerMonedas(monedas100, devolver100, 100);
        extraerMonedas(monedas50, devolver50, 50);
        extraerMonedas(monedas20, devolver20, 20);
        extraerMonedas(monedas10, devolver10, 10);
        extraerMonedas(monedas5, devolver5, 5);
    }

    private void extraerMonedas(Pila pila, int cantidad, int valor) {
        for (int i = 0; i < cantidad; i++) {
            pila.desapilar();
            console.writeln("Moneda devuelta: " + valor + " centimos");
        }
    }

    public void cancelarCompra() {
        while (!monedasUsuario.estaVacia()) {
            int moneda = monedasUsuario.desapilar();
            saldo = saldo - moneda;
            console.writeln("Moneda devuelta: " + moneda + " centimos");
        }
    }

    public void añadirCanal(Canal canal) {
        if (canales.buscar(canal.getCodigo()) == null) {
            canales.insertar(canal);
        }
    }

    public void reponerCanal(int codigo, int cantidad) {
        assert cantidad > 0;
        Canal localizador = canales.buscar(codigo);
        if (localizador != null) {
            for (int i = 0; i < cantidad; i++) {
                localizador.reponer(1);
            }
        }
    }

    public boolean comprar(int codigo) {

        Canal canal = canales.buscar(codigo);

        if (canal == null) {
            console.writeln("El canal no existe");
            cancelarCompra();
            return false;
        }

        if (canal.estaAgotado()) {
            console.writeln("El canal esta agotado");
            cancelarCompra();
            return false;
        }

        if (saldo < canal.getPrecio()) {
            console.writeln("Saldo insuficiente");
            return false;
        }

        int cambio = saldo - canal.getPrecio();

        if (!tieneCambio(cambio)) {
            console.writeln("No hay cambio suficiente");
            cancelarCompra();
            return false;
        }

        canal.dispensar();

        console.writeln("Producto dispensado: " + canal.getNombre());

        devolverCambio();
        guardarMonedasUsuario();

        saldo = 0;

        return true;
    }

    private void guardarMonedasUsuario() {
        Pila monedasRechazadas = new Pila();

        while (!monedasUsuario.estaVacia()) {
            int valor = monedasUsuario.desapilar();

            int rechazadas = reponerMonedas(valor, 1);

            if (rechazadas > 0) {
                monedasRechazadas.apilar(valor);
            }
        }

        while (!monedasRechazadas.estaVacia()) {
            int valor = monedasRechazadas.desapilar();
            console.writeln("Moneda devuelta: " + valor + " centimos");
        }
    }

    public void mostrarEstado() {
        console.writeln("\n==========================================");
        console.writeln("          ESTADO DE LA MAQUINA");
        console.writeln("==========================================");

        console.writeln("\nSaldo del cliente: " + saldo + " centimos");

        canales.mostrar(console);

        console.writeln("\n--- RESERVAS DE MONEDAS ---");

        console.writeln("Monedas de 2 euros:");
        monedas200.mostrar();

        console.writeln("Monedas de 1 euro:");
        monedas100.mostrar();

        console.writeln("Monedas de 50 centimos:");
        monedas50.mostrar();

        console.writeln("Monedas de 20 centimos:");
        monedas20.mostrar();

        console.writeln("Monedas de 10 centimos:");
        monedas10.mostrar();

        console.writeln("Monedas de 5 centimos:");
        monedas5.mostrar();

        console.writeln("\n--- MONEDAS DEL CLIENTE ---");
        monedasUsuario.mostrar();

        console.writeln("\n==========================================");
    }
}
