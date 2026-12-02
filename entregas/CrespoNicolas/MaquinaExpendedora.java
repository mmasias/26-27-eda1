class Producto {
    String nombre;
    String lote;

    public Producto(String nombre, String lote) {
        this.nombre = nombre;
        this.lote = lote;
    }
}

class Canal {
    int codigo;
    int precioCentimos;
    Cola<Producto> unidades;

    public Canal(int codigo, int precioCentimos) {
        this.codigo = codigo;
        this.precioCentimos = precioCentimos;
        this.unidades = new Cola<>();
    }

    public void reponer(Producto p) {
        unidades.encolar(p);
    }
}

class TuboMonedas {
    int valorCentimos;
    Pila<Integer> monedas;

    public TuboMonedas(int valorCentimos, int capacidad) {
        this.valorCentimos = valorCentimos;
        this.monedas = new Pila<>(capacidad);
    }
}

public class MaquinaExpendedora {
    private Lista<Canal> canales;
    private Lista<TuboMonedas> tubosCambio;
    private Pila<Integer> monedasInsertadas;
    private Lista<Integer> cajonRecaudador;
    private int saldoActualCentimos;

    public MaquinaExpendedora(int capacidadPorTubo) {
        canales = new Lista<>();
        tubosCambio = new Lista<>();
        monedasInsertadas = new Pila<>(100);
        cajonRecaudador = new Lista<>();
        saldoActualCentimos = 0;

        int[] valores = {200, 100, 50, 20, 10, 5};
        for (int v : valores) {
            tubosCambio.insertar(new TuboMonedas(v, capacidadPorTubo));
        }
    }

    public void agregarCanal(Canal c) {
        canales.insertar(c);
    }

    public void cargarCambioInicial(int valorCentimos, int cantidad) {
        TuboMonedas tubo = buscarTubo(valorCentimos);
        if (tubo != null) {
            for (int i = 0; i < cantidad; i++) {
                tubo.monedas.apilar(valorCentimos);
            }
        }
    }

    private TuboMonedas buscarTubo(int valorCentimos) {
        for (int i = 0; i < tubosCambio.tamano(); i++) {
            TuboMonedas t = tubosCambio.obtener(i);
            if (t.valorCentimos == valorCentimos) return t;
        }
        return null;
    }

    private Canal buscarCanal(int codigo) {
        for (int i = 0; i < canales.tamano(); i++) {
            Canal c = canales.obtener(i);
            if (c.codigo == codigo) return c;
        }
        return null;
    }

    public void insertarMoneda(int valorCentimos) {
        if (buscarTubo(valorCentimos) == null) {
            System.out.println("[RECHAZO] Moneda no admitida: " + valorCentimos + " cts.");
            return;
        }
        monedasInsertadas.apilar(valorCentimos);
        saldoActualCentimos += valorCentimos;
        System.out.println("[MONEDA] +" + valorCentimos + " cts | Saldo actual: " + saldoActualCentimos + " cts");
    }

    public void cancelar() {
        System.out.print("[CANCELAR] Devolviendo monedas exactas insertadas: ");
        if (monedasInsertadas.estaVacia()) {
            System.out.println("0 cts.");
            return;
        }
        while (!monedasInsertadas.estaVacia()) {
            System.out.print(monedasInsertadas.desapilar() + "cts ");
        }
        System.out.println("(Total: " + saldoActualCentimos + " cts)");
        saldoActualCentimos = 0;
    }

    public void seleccionarProducto(int codigo) {
        Canal canal = buscarCanal(codigo);

        if (canal == null) {
            System.out.println("[ERROR] Código " + codigo + " no existe. Saldo conservado: " + saldoActualCentimos + " cts.");
            return;
        }

        if (canal.unidades.estaVacia()) {
            System.out.println("[AGOTADO] El canal " + codigo + " está vacío. Elija otro producto o pulse cancelar. Saldo: " + saldoActualCentimos + " cts.");
            return;
        }

        if (saldoActualCentimos < canal.precioCentimos) {
            int falta = canal.precioCentimos - saldoActualCentimos;
            System.out.println("[SALDO INSUFICIENTE] Cuesta " + canal.precioCentimos + " cts. Faltan " + falta + " cts.");
            return;
        }

        int cambioNecesario = saldoActualCentimos - canal.precioCentimos;

        Lista<Integer> monedasCambio = calcularCambio(cambioNecesario);
        if (cambioNecesario > 0 && monedasCambio == null) {
            System.out.println("[SIN CAMBIO] No hay monedas suficientes para devolver " + cambioNecesario + " cts. Operación abortada.");
            cancelar();
            return;
        }

        consolidarMonedasInsertadas();
        dispensarCambio(monedasCambio);

        Producto p = canal.unidades.desencolar();
        saldoActualCentimos = 0;
        System.out.println("[VENTA OK] Dispensado: " + p.nombre + " (" + p.lote + "). Cambio devuelto: " + cambioNecesario + " cts.");
    }

    private Lista<Integer> calcularCambio(int restante) {
        Lista<Integer> resultado = new Lista<>();
        if (restante == 0) return resultado;

        for (int i = 0; i < tubosCambio.tamano(); i++) {
            TuboMonedas tubo = tubosCambio.obtener(i);
            int disponibles = tubo.monedas.tamano();
            while (restante >= tubo.valorCentimos && disponibles > 0) {
                resultado.insertar(tubo.valorCentimos);
                restante -= tubo.valorCentimos;
                disponibles--;
            }
        }
        return (restante == 0) ? resultado : null;
    }

    private void consolidarMonedasInsertadas() {
        while (!monedasInsertadas.estaVacia()) {
            int moneda = monedasInsertadas.desapilar();
            TuboMonedas tubo = buscarTubo(moneda);
            if (!tubo.monedas.apilar(moneda)) {
                cajonRecaudador.insertar(moneda);
                System.out.println("   -> [INFO] Tubo de " + moneda + " cts lleno. Moneda enviada al cajón recaudador.");
            }
        }
    }

    private void dispensarCambio(Lista<Integer> monedasCambio) {
        if (monedasCambio.tamano() == 0) return;
        System.out.print("   -> Monedas de cambio entregadas: ");
        for (int i = 0; i < monedasCambio.tamano(); i++) {
            int valor = monedasCambio.obtener(i);
            TuboMonedas tubo = buscarTubo(valor);
            tubo.monedas.desapilar();
            System.out.print(valor + "cts ");
        }
        System.out.println();
    }
}
