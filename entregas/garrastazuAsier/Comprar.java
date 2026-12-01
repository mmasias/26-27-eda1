package entregas.garrastazuAsier;

public class Comprar {
    public void comprar(String codigo) {

    Canal canal =
            buscarCanal(codigo);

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

    double cambio =
            dinero - precio;

    if (cambio > 0) {

        boolean posible =
                devolverCambio(cambio);

        if (!posible) {

            System.out.println(
                    "No hay cambio suficiente."
            );

            return;
        }
    }

    Producto producto =
            canal.vender();

    System.out.println(
            "Producto vendido: "
            + producto
    );

    guardarSaldoEnTubos();

    if (cambio > 0) {

        System.out.println(
                "Cambio devuelto: "
                + cambio
                + " €"
        );
    }
}
}
