public class MaquinaExpendedora {
    private ListaCanales listaCanales;
    private ListaMonedero listaMonedero;
    protected int saldoActual;

    public MaquinaExpendedora() {
        listaCanales = new ListaCanales();
        listaMonedero = new ListaMonedero();
        saldoActual = 0;
    }

    public static void main(String[] args) {
        Menu menu = new Menu();

        crearMaquina();

        menu.desplegarMenu();
    }

    private static void crearMaquina() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'crearMaquina'");
    }

}
