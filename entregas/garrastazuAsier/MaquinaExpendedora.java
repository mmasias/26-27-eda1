package entregas.garrastazuAsier;

public class MaquinaExpendedora {

    private Lista canales;
    private Saldo saldo;

    public MaquinaExpendedora() {
        canales = new Lista(10);
        saldo = new Saldo(20);
    }

    public void agregarCanal(Canal canal) {
        canales.insertar(canal);
    }

    public void insertarMoneda(Moneda moneda) {

        if (!monedaValida(moneda)) {

            System.out.println(
                    "Moneda no aceptada: "
                    + moneda
            );

            return;
        }

        saldo.insertarMoneda(moneda);

        System.out.println(
                "Moneda introducida: "
                + moneda
        );
    }

    private boolean monedaValida(Moneda moneda) {

        double valor = moneda.getValor();

        return valor == 0.10
                || valor == 0.20
                || valor == 0.50
                || valor == 1.0
                || valor == 2.0;
    }

    public void reponerProducto(
            String codigo,
            int cantidad) {

        Canal canal = buscarCanal(codigo);

        if (canal == null) {
            System.out.println(
                    "El canal no existe."
            );
            return;
        }

        for (int i = 0; i < cantidad; i++) {
            canal.reponer(
                    canal.getProducto()
            );
        }

        System.out.println(
                "Se han repuesto "
                + cantidad
                + " unidades en "
                + codigo
        );
    }

    private Canal buscarCanal(String codigo) {

        for (int i = 0;
            i < canales.getCantidad();
            i++) {

            Canal canal =
                    (Canal) canales.obtener(i);

            if (canal.getCodigo().equals(codigo)) {
                return canal;
            }
        }

        return null;
    }

    public void mostrarCanales() {

        System.out.println(
                "----- CANALES -----"
        );

        for (int i = 0;
            i < canales.getCantidad();
            i++) {

            Canal canal =
                    (Canal) canales.obtener(i);

            System.out.println(canal);
        }
    }

    public void seleccionarCanal(String codigo) {

    Canal canal = buscarCanal(codigo);

    if (canal == null) {

        System.out.println(
                "El codigo "
                + codigo
                + " no existe."
        );

        return;
    }

    System.out.println(
            "Producto seleccionado: "
            + canal.getProducto()
    );
    }

    public void comprar(String codigo) {

    Canal canal = buscarCanal(codigo);

    if (canal == null) {

        System.out.println(
                "El codigo "
                + codigo
                + " no existe."
        );

        return;
    }

    if (canal.estaVacio()) {

        System.out.println(
                "El canal esta vacio."
        );

        return;
    }

    double precio =
            canal.getProducto().getPrecio();

    double dinero =
            saldo.calcularTotal();

    if (dinero < precio) {

        System.out.println(
                "Saldo insuficiente."
        );

        System.out.println(
                "Precio: "
                + precio
                + " €"
        );

        System.out.println(
                "Saldo: "
                + dinero
                + " €"
        );

        return;
    }

    Producto producto =
            canal.vender();

    System.out.println(
            "Producto vendido: "
            + producto
    );
    }
}