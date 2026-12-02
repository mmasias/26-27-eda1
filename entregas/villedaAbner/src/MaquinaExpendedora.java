public class MaquinaExpendedora {
    private  ListaCanales listaCanales;
    private  ListaMonedero listaMonedero;
    protected int saldoActual;

    public MaquinaExpendedora() {
        listaCanales = new ListaCanales();
        listaMonedero = new ListaMonedero();
        saldoActual = 0;
    }

    public static void main(String[] args) {
        Menu menu = new Menu();
        MaquinaExpendedora maquina = new MaquinaExpendedora();
        maquina.crearMaquina();

        boolean haTerminado = false;

        do {
            int opcion = menu.desplegarMenu(maquina.obtenerSaldo());

            switch (opcion) {
                case 1:
                    int moneda = menu.recibirDinero();
                    maquina.insertarMoneda(moneda);
                    break;
                case 2:
                    int canal = menu.pedirCanal();
                    maquina.seleccionarCanal(canal);
                    break;
                case 3:
                    maquina.cancelar();
                    break;
                case 0:
                    haTerminado = true;
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }
        } while (!haTerminado);
    }

    public void crearMaquina() {
        listaCanales.añadirCanal(33, 100);
        listaCanales.añadirCanal(44, 140);
        listaCanales.añadirCanal(55, 250);
        listaCanales.añadirCanal(66, 20);
        listaCanales.añadirCanal(77, 110);

        listaMonedero.añadirTubo(200);
        listaMonedero.añadirTubo(100);
        listaMonedero.añadirTubo(50);
        listaMonedero.añadirTubo(20);
        listaMonedero.añadirTubo(10);
        listaMonedero.añadirTubo(5);

    }

    public boolean insertarMoneda(int valor) {
        Tubo tubo = listaMonedero.buscarTubo(valor);

        if (tubo == null) {
            System.out.println("Moneda no aceptada: " + valor + " centimos.");
            return false;
        }
        if (tubo.estaLleno()) {
            System.out.println("Tubo de " + valor + " lleno. Moneda devuelta.");
            return false;
        }

        tubo.meterMoneda(valor);
        saldoActual = saldoActual + valor;
        System.out.println("Saldo actual: " + saldoActual + " centimos.");
        return true;
    }

    public int obtenerSaldo() {
        return saldoActual;
    }

    public boolean puedeDarCambio(int cambioNecesario) {
        NodoTubo actual = listaMonedero.obtenerPrimero();
        int restante = cambioNecesario;

        while (actual != null && restante > 0) {
            Tubo tubo = actual.getTubo();
            int valor = tubo.valorMoneda();
            int disponibles = tubo.obtenerCantidad();

            while (restante >= valor && disponibles > 0) {
                restante = restante - valor;
                disponibles--;
            }
            actual = actual.getSiguiente();
        }
        return restante == 0;
    }

    private void darCambio(int cambio) {
        NodoTubo actual = listaMonedero.obtenerPrimero();
        int restante = cambio;

        while (actual != null && restante > 0) {
            Tubo tubo = actual.getTubo();
            int valor = tubo.valorMoneda();

            while (restante >= valor && !tubo.estaVacio()) {
                int moneda = tubo.sacarMoneda();
                System.out.println("Devuelta moneda de " + moneda + " centimos.");
                restante = restante - valor;
            }
            actual = actual.getSiguiente();
        }
    }

    public void cancelar() {
        if (saldoActual == 0) {
            System.out.println("No hay saldo para devolver.");
            return;
        }
        System.out.println("Operacion cancelada. Devolviendo " + saldoActual + " centimos...");
        darCambio(saldoActual);
        saldoActual = 0;
    }

    public void seleccionarCanal(int numeroCanal) {
        Canal canal = listaCanales.buscarCanal(numeroCanal);

        if (canal == null) {
            System.out.println("El canal " + numeroCanal + " no existe.");
            return;
        }
        if (canal.estaVacio()) {
            System.out.println("El canal " + numeroCanal + " esta vacio.");
            return;
        }

        int precio = canal.obtenerPrecio();
        if (saldoActual < precio) {
            System.out.println("Saldo insuficiente. Faltan " + (precio - saldoActual) + " centimos.");
            return;
        }

        int cambio = saldoActual - precio;
        if (cambio > 0 && !puedeDarCambio(cambio)) {
            System.out.println("No hay cambio suficiente. Operacion cancelada.");
            cancelar();
            return;
        }

        int lote = canal.sacarUnidad();
        System.out.println("Entregando producto del canal " + numeroCanal + " (lote " + lote + ").");
        
        if (cambio > 0) {
            darCambio(cambio);
        }
        saldoActual = 0;
    }

}
