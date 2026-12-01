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

        saldo.insertarMoneda(moneda);

        System.out.println(
                "Moneda introducida: " + moneda
        );
    }

    public void mostrarCanales() {

        System.out.println("----- CANALES -----");

        for (int i = 0; i < canales.getCantidad(); i++) {

            Canal canal = (Canal) canales.obtener(i);

            System.out.println(canal);
        }
    }
}
