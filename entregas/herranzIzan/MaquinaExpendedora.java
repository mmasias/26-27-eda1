public class MaquinaExpendedora {

    private static final int[] VALORES = {200, 100, 50, 20, 10, 5};

    private ListaCanales canales;
    private PilaMonedas monedasInsertadas;
    private DepositoMonedas[] depositos;
    private int[] monedasSobrantes;
    private FichaCanal fichas;

    private static class FichaCanal {
        String codigo;
        String nombre;
        int precio;
        FichaCanal siguiente;

        FichaCanal(String codigo, String nombre, int precio,
                   FichaCanal siguiente) {
            this.codigo = codigo;
            this.nombre = nombre;
            this.precio = precio;
            this.siguiente = siguiente;
        }
    }

    public MaquinaExpendedora(int capacidadDeposito) {
        if (capacidadDeposito <= 0) {
            throw new IllegalArgumentException("Capacidad no valida");
        }

        canales = new ListaCanales();
        monedasInsertadas = new PilaMonedas();
        depositos = new DepositoMonedas[VALORES.length];
        monedasSobrantes = new int[VALORES.length];
        fichas = null;

        for (int i = 0; i < VALORES.length; i++) {
            depositos[i] = new DepositoMonedas(
                VALORES[i], capacidadDeposito
            );
        }
    }

    private int posicionMoneda(int valor) {
        for (int i = 0; i < VALORES.length; i++) {
            if (VALORES[i] == valor) {
                return i;
            }
        }
        return -1;
    }

    private FichaCanal buscarFicha(String codigo) {
        FichaCanal actual = fichas;

        while (actual != null) {
            if (actual.codigo.equals(codigo)) {
                return actual;
            }
            actual = actual.siguiente;
        }

        return null;
    }

    public boolean registrarCanal(String codigo, String nombre, int precio) {
        if (codigo == null || codigo.isEmpty()
                || nombre == null || nombre.isEmpty()
                || precio <= 0 || buscarFicha(codigo) != null) {
            return false;
        }

        if (!canales.agregar(new Canal(codigo))) {
            return false;
        }

        fichas = new FichaCanal(codigo, nombre, precio, fichas);
        return true;
    }

    public boolean reponer(String codigo, int cantidad) {
        Canal canal = canales.buscar(codigo);
        FichaCanal ficha = buscarFicha(codigo);

        if (canal == null || ficha == null || cantidad <= 0) {
            return false;
        }

        for (int i = 0; i < cantidad; i++) {
            canal.reponer(new Producto(ficha.nombre, ficha.precio));
        }

        return true;
    }

    public void mostrarCanales() {
        FichaCanal actual = fichas;

        while (actual != null) {
            Canal canal = canales.buscar(actual.codigo);

            System.out.println(
                actual.codigo + " - " + actual.nombre
                + " - " + actual.precio + " centimos"
                + " - Unidades: " + canal.getCantidad()
            );

            actual = actual.siguiente;
        }
    }

    public boolean cargarCambio(int valor, int cantidad) {
        int posicion = posicionMoneda(valor);

        if (posicion == -1 || cantidad < 0) {
            return false;
        }

        if (cantidad > depositos[posicion].getCapacidad()
                       - depositos[posicion].getCantidad()) {
            return false;
        }

        for (int i = 0; i < cantidad; i++) {
            depositos[posicion].ingresarMoneda();
        }

        return true;
    }

    public boolean insertarMoneda(int valor) {
        if (posicionMoneda(valor) == -1) {
            System.out.println("Moneda no aceptada: " + valor);
            return false;
        }

        monedasInsertadas.apilar(valor);

        System.out.println(
            "Moneda introducida: " + valor
            + ". Saldo: " + monedasInsertadas.getSaldo()
        );

        return true;
    }

    public int getSaldo() {
        return monedasInsertadas.getSaldo();
    }

    private int[] calcularCambio(int cambio) {
        int[] elegidas = new int[VALORES.length];

        for (int i = 0; i < elegidas.length; i++) {
            elegidas[i] = -1;
        }

        int restante = cambio;
        int posicion = 0;

        while (posicion >= 0) {
            if (posicion == VALORES.length) {
                if (restante == 0) {
                    return elegidas;
                }

                posicion--;
                continue;
            }

            if (elegidas[posicion] == -1) {
                int disponibles = depositos[posicion].getCantidad();
                int necesarias = restante / VALORES[posicion];

                elegidas[posicion] = Math.min(disponibles, necesarias);
                restante -= elegidas[posicion] * VALORES[posicion];
                posicion++;
            } else {
                restante += elegidas[posicion] * VALORES[posicion];
                elegidas[posicion]--;

                if (elegidas[posicion] >= 0) {
                    restante -= elegidas[posicion] * VALORES[posicion];
                    posicion++;
                } else {
                    posicion--;
                }
            }
        }

        return null;
    }

    public boolean comprar(String codigo) {
        Canal canal = canales.buscar(codigo);
        FichaCanal ficha = buscarFicha(codigo);

        if (canal == null || ficha == null) {
            System.out.println("El codigo no existe");
            return false;
        }

        if (canal.estaAgotado()) {
            System.out.println("El canal esta agotado");
            return false;
        }

        int saldo = monedasInsertadas.getSaldo();

        if (saldo < ficha.precio) {
            System.out.println(
                "Saldo insuficiente. Faltan "
                + (ficha.precio - saldo) + " centimos"
            );
            return false;
        }

        int cambio = saldo - ficha.precio;
        int[] monedasCambio = calcularCambio(cambio);

        if (monedasCambio == null) {
            System.out.println("No hay cambio exacto disponible");
            return false;
        }
 
        for (int i = 0; i < VALORES.length; i++) {
            for (int j = 0; j < monedasCambio[i]; j++) {
                depositos[i].retirarMoneda();
                System.out.println("Cambio: " + VALORES[i] + " centimos");
            }
        }

        while (!monedasInsertadas.estaVacia()) {
            int moneda = monedasInsertadas.desapilar();
            int posicion = posicionMoneda(moneda);

            if (!depositos[posicion].ingresarMoneda()) {
                monedasSobrantes[posicion]++;
                System.out.println(
                    "Deposito lleno. Moneda apartada: "
                    + moneda + " centimos"
                );
            }
        }

        Producto vendido = canal.dispensar();

        System.out.println("Producto dispensado: " + vendido.getNombre());
        System.out.println("Compra realizada correctamente");

        return true;
    }

    public void cancelar() {
        if (monedasInsertadas.estaVacia()) {
            System.out.println("No hay monedas para devolver");
            return;
        }

        System.out.println("Operacion cancelada");

        while (!monedasInsertadas.estaVacia()) {
            int moneda = monedasInsertadas.desapilar();
            System.out.println("Moneda devuelta: " + moneda + " centimos");
        }
    }

    public int consultarSobrantes(int valor) {
        int posicion = posicionMoneda(valor);

        if (posicion == -1) {
            return 0;
        }

        return monedasSobrantes[posicion];
    }

    public int consultarMonedasCambio(int valor) {
        int posicion = posicionMoneda(valor);

        if (posicion == -1) {
            return 0;
        }

        return depositos[posicion].getCantidad();
    }
}

