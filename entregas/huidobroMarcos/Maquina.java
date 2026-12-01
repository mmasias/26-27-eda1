
package entregas.huidobroMarcos;

public class Maquina {

    private Lista<Canal> canales;
    private Lista<TipoMoneda> monedas;
    private Pila<Moneda> dineroIntroducido;
    private int saldo;


    public Maquina() {

        canales = new Lista<>();
        monedas = new Lista<>();
        dineroIntroducido = new Pila<>();

        saldo = 0;

        monedas.insertar(new TipoMoneda(5, 20));
        monedas.insertar(new TipoMoneda(10, 20));
        monedas.insertar(new TipoMoneda(20, 20));
        monedas.insertar(new TipoMoneda(50, 20));
        monedas.insertar(new TipoMoneda(100, 20));
        monedas.insertar(new TipoMoneda(200, 20));
    }


    public void agregarCanal(Canal canal) {

        if (canal != null) {
            canales.insertar(canal);
        }
    }


    public Canal buscarCanal(int codigo) {

        Nodo<Canal> actual = canales.getPrimero();

        while (actual != null) {

            if (actual.getDato().getCodigo() == codigo) {
                return actual.getDato();
            }

            actual = actual.getSiguiente();
        }

        return null;
    }


    private TipoMoneda buscarMoneda(int valor) {

        Nodo<TipoMoneda> actual = monedas.getPrimero();

        while (actual != null) {

            if (actual.getDato().getValor() == valor) {
                return actual.getDato();
            }

            actual = actual.getSiguiente();
        }

        return null;
    }


    public int getSaldo() {
        return saldo;
    }


    public boolean insertarMoneda(int valor) {

        TipoMoneda tipo = buscarMoneda(valor);

        if (tipo == null) {

            System.out.println("Moneda no admitida.");
            return false;
        }

        Moneda nueva = new Moneda(valor);

        dineroIntroducido.apilar(nueva);
        saldo += valor;

        System.out.println(
            "Moneda introducida: " + valor + " centimos."
        );

        return true;
    }


    public void reponerMonedas(int valor, int cantidad) {

        TipoMoneda tipo = buscarMoneda(valor);

        if (tipo == null || cantidad <= 0) {
            System.out.println("Reposicion no valida.");
            return;
        }

        for (int i = 0; i < cantidad; i++) {

            if (tipo.estaLlena()) {

                System.out.println("Tubo lleno.");
                break;

            }

            tipo.agregarMoneda();
        }
    }


    private int[] calcularCambio(int cambio) {

        int[] valores = {200, 100, 50, 20, 10, 5};
        int[] disponibles = new int[6];

        Nodo<TipoMoneda> actual = monedas.getPrimero();

   
        while (actual != null) {

            int valor = actual.getDato().getValor();

            for (int i = 0; i < 6; i++) {

                if (valores[i] == valor) {

                    disponibles[i] =
                        actual.getDato().getCantidad();
                }
            }

            actual = actual.getSiguiente();
        }

        boolean[][] posible =
            new boolean[7][cambio + 1];

        int[][] usados =
            new int[7][cambio + 1];


        posible[0][0] = true;


        for (int i = 0; i < 6; i++) {

            for (int suma = 0; suma <= cambio; suma++) {

                if (posible[i][suma]) {

                    int maximo = disponibles[i];


                    int limite =
                        (cambio - suma) / valores[i];

                    if (maximo > limite) {
                        maximo = limite;
                    }


                    for (int j = 0; j <= maximo; j++) {

                        int nuevaSuma =
                            suma + j * valores[i];

                        if (!posible[i + 1][nuevaSuma]) {

                            posible[i + 1][nuevaSuma] = true;

                            usados[i + 1][nuevaSuma] = j;
                        }
                    }
                }
            }
        }


        if (!posible[6][cambio]) {
            return null;
        }


        int[] resultado = new int[6];

        int suma = cambio;

        for (int i = 6; i > 0; i--) {

            int cantidad = usados[i][suma];

            resultado[i - 1] = cantidad;

            suma -= cantidad * valores[i - 1];
        }

        return resultado;
    }


    private void devolverCambio(int[] cambio) {

        int[] valores = {200, 100, 50, 20, 10, 5};

        for (int i = 0; i < 6; i++) {

            if (cambio[i] > 0) {

                TipoMoneda tipo =
                    buscarMoneda(valores[i]);

                tipo.quitarMonedas(cambio[i]);

                System.out.println(
                    "Devolviendo " + cambio[i]
                    + " monedas de " + valores[i]
                    + " centimos."
                );
            }
        }
    }


    private void guardarDineroIntroducido() {

        while (!dineroIntroducido.estaVacia()) {

            Moneda moneda =
                dineroIntroducido.desapilar();

            TipoMoneda tipo =
                buscarMoneda(moneda.getValor());

            if (!tipo.estaLlena()) {

                tipo.agregarMoneda();

            } else {

                System.out.println(
                    "Moneda enviada a recaudacion: "
                    + moneda.getValor()
                    + " centimos."
                );
            }
        }

        saldo = 0;
    }


    public void comprar(int codigo) {

        Canal canal = buscarCanal(codigo);


        if (canal == null) {

            System.out.println("Codigo inexistente.");
            return;
        }


        if (canal.estaAgotado()) {

            System.out.println("Producto agotado.");
            return;
        }


        if (saldo < canal.getPrecio()) {

            System.out.println("Saldo insuficiente.");
            return;
        }


        int cambioNecesario =
            saldo - canal.getPrecio();

        int[] cambio =
            calcularCambio(cambioNecesario);


        if (cambio == null) {

            System.out.println(
                "No se puede devolver el cambio exacto."
            );

            cancelar();
            return;
        }


        String producto = canal.vender();


        devolverCambio(cambio);


        guardarDineroIntroducido();

        System.out.println(
            "Producto dispensado: " + producto
        );

        System.out.println(
            "Compra realizada correctamente."
        );
    }


    public void cancelar() {

        if (dineroIntroducido.estaVacia()) {

            System.out.println(
                "No hay dinero que devolver."
            );

            return;
        }

        System.out.println("Operacion cancelada.");


        while (!dineroIntroducido.estaVacia()) {

            Moneda moneda =
                dineroIntroducido.desapilar();

            System.out.println(
                "Devolviendo moneda de "
                + moneda.getValor()
                + " centimos."
            );
        }


        saldo = 0;
    }
}
