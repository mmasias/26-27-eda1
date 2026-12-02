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
        MaquinaExpendedora maquina = new MaquinaExpendedora();
        maquina.crearMaquina();

        menu.desplegarMenu();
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

}
