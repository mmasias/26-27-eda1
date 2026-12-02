package entregas;

public class Monedero {
    private Lista<Tubo> tubos;
    private Pila<Moneda> deposito;
    private int saldo;
    private int hucha;
    private PlanificadorCambio planificador;

    public Monedero() {
        tubos = new Lista<>();
        deposito = new Pila<>();
        saldo = 0;
        hucha = 0;
        planificador = new PlanificadorCambio();
    }

    public void instalarTubo(int valor, int capacidad) {
        assert tubos.estaVacia() || tubos.obtener(tubos.tamano() - 1).getValor() > valor;
        tubos.insertarAlFinal(new Tubo(valor, capacidad));
    }

    public void cargarTubo(int valor, int cantidad) {
        Tubo tubo = buscarTubo(valor);
        assert tubo != null;
        for (int i = 0; i < cantidad && !tubo.estaLleno(); i++) {
            tubo.guardar(new Moneda(valor));
        }
    }

    public boolean acepta(int valor) {
        return buscarTubo(valor) != null;
    }

    public void insertar(Moneda moneda) {
        assert acepta(moneda.getValor());
        deposito.apilar(moneda);
        saldo += moneda.getValor();
    }

    public int getSaldo() {
        return saldo;
    }

    public boolean hayMonedasInsertadas() {
        return !deposito.estaVacia();
    }

    public int[] planificarCambio(int importe) {
        int[] valores = new int[tubos.tamano()];
        int[] disponibles = new int[tubos.tamano()];
        int[] entrantes = contarDepositoPorTubo();
        for (int i = 0; i < tubos.tamano(); i++) {
            Tubo tubo = tubos.obtener(i);
            valores[i] = tubo.getValor();
            disponibles[i] = tubo.cantidad() + Math.min(entrantes[i], tubo.huecos());
        }
        int[] plan = planificador.planificar(importe, valores, disponibles);
        if (plan != null && importe > 0) {
            Pantalla.interno("cambio", Euros.formatear(importe) + " por " + planificador.getMetodoUsado());
        }
        return plan;
    }

    public String cobrar(int[] plan) {
        guardarDepositoEnTubos();
        saldo = 0;
        return entregarCambio(plan);
    }

    public String devolverDeposito() {
        String devueltas = "";
        while (!deposito.estaVacia()) {
            devueltas += deposito.desapilar() + " ";
        }
        saldo = 0;
        return devueltas.trim();
    }

    private int[] contarDepositoPorTubo() {
        int[] entrantes = new int[tubos.tamano()];
        Pila<Moneda> auxiliar = new Pila<>();
        while (!deposito.estaVacia()) {
            Moneda moneda = deposito.desapilar();
            entrantes[posicionDeTubo(moneda.getValor())]++;
            auxiliar.apilar(moneda);
        }
        while (!auxiliar.estaVacia()) {
            deposito.apilar(auxiliar.desapilar());
        }
        return entrantes;
    }

    private void guardarDepositoEnTubos() {
        while (!deposito.estaVacia()) {
            Moneda moneda = deposito.desapilar();
            Tubo tubo = buscarTubo(moneda.getValor());
            if (tubo.estaLleno()) {
                hucha += moneda.getValor();
                Pantalla.interno("tubos", "tubo de " + moneda + " lleno: la moneda va a la hucha (no sirve para cambio)");
            } else {
                tubo.guardar(moneda);
            }
        }
    }

    private String entregarCambio(int[] plan) {
        String cambio = "";
        for (int i = 0; i < plan.length; i++) {
            Tubo tubo = tubos.obtener(i);
            for (int k = 0; k < plan[i]; k++) {
                cambio += tubo.sacar() + " ";
            }
        }
        return cambio.trim();
    }

    private Tubo buscarTubo(int valor) {
        int posicion = posicionDeTubo(valor);
        return posicion < 0 ? null : tubos.obtener(posicion);
    }

    private int posicionDeTubo(int valor) {
        for (int i = 0; i < tubos.tamano(); i++) {
            if (tubos.obtener(i).getValor() == valor) {
                return i;
            }
        }
        return -1;
    }

    public void imprimir() {
        String estado = "";
        for (int i = 0; i < tubos.tamano(); i++) {
            estado += tubos.obtener(i) + "  ";
        }
        Pantalla.interno("tubos", estado + "| hucha: " + Euros.formatear(hucha));
    }
}