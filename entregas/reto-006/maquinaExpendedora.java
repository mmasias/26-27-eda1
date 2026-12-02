public class maquinaExpendedora {

    private listaCanales canales;

    private pila monedasUsuario;

    private pila monedas5;
    private pila monedas10;
    private pila monedas20;
    private pila monedas50;
    private pila monedas100;
    private pila monedas200;

    private int saldo;

    private int cantidad5;
    private int cantidad10;
    private int cantidad20;
    private int cantidad50;
    private int cantidad100;
    private int cantidad200;

    private int pendientes5;
    private int pendientes10;
    private int pendientes20;
    private int pendientes50;
    private int pendientes100;
    private int pendientes200;

    private final int capacidadMaxima = 10;

    public maquinaExpendedora() {
        canales = new listaCanales();

        monedasUsuario = new pila();

        monedas5 = new pila();
        monedas10 = new pila();
        monedas20 = new pila();
        monedas50 = new pila();
        monedas100 = new pila();
        monedas200 = new pila();

        saldo = 0;

        cantidad5 = 0;
        cantidad10 = 0;
        cantidad20 = 0;
        cantidad50 = 0;
        cantidad100 = 0;
        cantidad200 = 0;

        pendientes5 = 0;
        pendientes10 = 0;
        pendientes20 = 0;
        pendientes50 = 0;
        pendientes100 = 0;
        pendientes200 = 0;
    }

    public void agregarCanal(int codigo, String nombre, int precio) {
        if (canales.buscar(codigo) != null) {
            System.out.println("Ya existe un canal con ese codigo.");
        } else if (precio <= 0) {
            System.out.println("El precio debe ser mayor que cero.");
        } else {
            canal nuevoCanal = new canal(codigo, nombre, precio);
            canales.insertar(nuevoCanal);

            System.out.println("Canal añadido correctamente.");
        }
    }

    public void reponerCanal(int codigo, int cantidad) {
        canal canalBuscado = canales.buscar(codigo);

        if (canalBuscado == null) {
            System.out.println("El canal no existe.");
        } else if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que cero.");
        } else {
            canalBuscado.reponer(cantidad);

            System.out.println("Productos repuestos correctamente.");
        }
    }
}