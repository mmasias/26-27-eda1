public class MaquinaExpendedora {
    private final ListaCanales canales = new ListaCanales();
    private final Pila monedasUsuario = new Pila();

    private final int[] valores = {200, 100, 50, 20, 10, 5};
    private final Pila[] tubos = new Pila[6];

    private final int CAPACIDAD = 10;
    private int saldo;
    private int depositoAuxiliar;

    public MaquinaExpendedora() {
        for (int i = 0; i < tubos.length; i++) {
            tubos[i] = new Pila();
        }
    }

    public void agregarCanal(Canal canal) {
        canales.insertar(canal);
    }

    private int buscarTubo(int valor) {
        for (int i = 0; i < valores.length; i++) {
            if (valores[i] == valor) {
                return i;
            }
        }

        return -1;
    }
}
public void insertarMoneda(int valor) {
    if (buscarTubo(valor) == -1) {
        System.out.println("Moneda no aceptada");
        return;
    }

    monedasUsuario.apilar(valor);
    saldo += valor;

    System.out.println("Saldo: " + saldo);
}

private void guardarMoneda(int valor) {
    int i = buscarTubo(valor);

    if (tubos[i].getCantidad() < CAPACIDAD) {
        tubos[i].apilar(valor);
    } else {
        depositoAuxiliar += valor;

        System.out.println(
            "Tubo lleno: " + valor + " al deposito auxiliar"
        );
    }
}

public void reponerMonedas(int valor, int cantidad) {
    if (buscarTubo(valor) == -1) {
        return;
    }

    for (int i = 0; i < cantidad; i++) {
        guardarMoneda(valor);
    }
}
public void cancelarCompra() {
    while (!monedasUsuario.estaVacia()) {
        System.out.println(
            "Moneda devuelta: " + monedasUsuario.desapilar()
        );
    }

    saldo = 0;
}

public int getSaldo() {
    return saldo;
}

public int getDepositoAuxiliar() {
    return depositoAuxiliar;
}
private int[] calcularCambio(int cambio) {
    int[] cantidades = new int[6];

    while (true) {
        int total = 0;

        for (int i = 0; i < 6; i++) {
            total += cantidades[i] * valores[i];
        }

        if (total == cambio) {
            return cantidades;
        }

        int posicion = 0;

        while (posicion < 6 &&
               cantidades[posicion] == tubos[posicion].getCantidad()) {

            cantidades[posicion] = 0;
            posicion++;
        }

        if (posicion == 6) {
            return null;
        }

        cantidades[posicion]++;
    }
}
public boolean comprar(int codigo) {
    Canal canal = canales.buscar(codigo);

    if (canal == null) {
        System.out.println("Codigo inexistente");
        return false;
    }

    if (canal.estaAgotado()) {
        System.out.println("Canal agotado");
        return false;
    }

    if (saldo < canal.getPrecio()) {
        System.out.println("Saldo insuficiente");
        return false;
    }

    int[] cambio = calcularCambio(saldo - canal.getPrecio());

    if (cambio == null) {
        System.out.println("No hay cambio exacto");
        cancelarCompra();
        return false;
    }

    System.out.println(
        "Producto: " + canal.getNombre() +
        ", unidad " + canal.dispensar()
    );

    for (int i = 0; i < 6; i++) {
        for (int j = 0; j < cambio[i]; j++) {
            System.out.println(
                "Cambio: " + tubos[i].desapilar()
            );
        }
    }

    while (!monedasUsuario.estaVacia()) {
        guardarMoneda(monedasUsuario.desapilar());
    }

    saldo = 0;
    return true;
}