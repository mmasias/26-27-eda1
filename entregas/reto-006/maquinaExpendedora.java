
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

    public boolean insertarMoneda(int valor) {
        if (valor == 5 && cantidad5 + pendientes5 < capacidadMaxima) {
            monedasUsuario.apilar(valor);
            pendientes5++;
        } else if (valor == 10 && cantidad10 + pendientes10 < capacidadMaxima) {
            monedasUsuario.apilar(valor);
            pendientes10++;
        } else if (valor == 20 && cantidad20 + pendientes20 < capacidadMaxima) {
            monedasUsuario.apilar(valor);
            pendientes20++;
        } else if (valor == 50 && cantidad50 + pendientes50 < capacidadMaxima) {
            monedasUsuario.apilar(valor);
            pendientes50++;
        } else if (valor == 100 && cantidad100 + pendientes100 < capacidadMaxima) {
            monedasUsuario.apilar(valor);
            pendientes100++;
        } else if (valor == 200 && cantidad200 + pendientes200 < capacidadMaxima) {
            monedasUsuario.apilar(valor);
            pendientes200++;
        } else {
            System.out.println("Moneda devuelta: moneda no valida o tubo lleno.");
            return false;
        }

        saldo += valor;

        System.out.println("Moneda introducida correctamente.");
        System.out.println("Saldo actual: " + saldo + " centimos.");

        return true;
    }

    public int cancelar() {
        int dineroDevuelto = 0;

        while (!monedasUsuario.esta_vacia()) {
            int moneda = monedasUsuario.desapilar();

            dineroDevuelto += moneda;
            quitarPendiente(moneda);
        }

        saldo = 0;

        System.out.println("Se devuelven " + dineroDevuelto + " centimos.");

        return dineroDevuelto;
    }

    private void quitarPendiente(int moneda) {
        if (moneda == 5) {
            pendientes5--;
        } else if (moneda == 10) {
            pendientes10--;
        } else if (moneda == 20) {
            pendientes20--;
        } else if (moneda == 50) {
            pendientes50--;
        } else if (moneda == 100) {
            pendientes100--;
        } else if (moneda == 200) {
            pendientes200--;
        }
    }

    private boolean hayCambio(int cambio) {
        for (int a = 0; a <= cantidad5; a++) {
            for (int b = 0; b <= cantidad10; b++) {
                for (int c = 0; c <= cantidad20; c++) {
                    for (int d = 0; d <= cantidad50; d++) {
                        for (int e = 0; e <= cantidad100; e++) {
                            for (int f = 0; f <= cantidad200; f++) {

                                int total = a * 5 + b * 10 + c * 20
                                        + d * 50 + e * 100 + f * 200;

                                if (total == cambio) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }

        return false;
    }

    private void quitarMonedas(pila monedas, int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            monedas.desapilar();
        }
    }

    private boolean devolverCambio(int cambio) {
        for (int a = 0; a <= cantidad5; a++) {
            for (int b = 0; b <= cantidad10; b++) {
                for (int c = 0; c <= cantidad20; c++) {
                    for (int d = 0; d <= cantidad50; d++) {
                        for (int e = 0; e <= cantidad100; e++) {
                            for (int f = 0; f <= cantidad200; f++) {

                                int total = a * 5 + b * 10 + c * 20
                                        + d * 50 + e * 100 + f * 200;

                                if (total == cambio) {
                                    quitarMonedas(monedas5, a);
                                    quitarMonedas(monedas10, b);
                                    quitarMonedas(monedas20, c);
                                    quitarMonedas(monedas50, d);
                                    quitarMonedas(monedas100, e);
                                    quitarMonedas(monedas200, f);

                                    cantidad5 -= a;
                                    cantidad10 -= b;
                                    cantidad20 -= c;
                                    cantidad50 -= d;
                                    cantidad100 -= e;
                                    cantidad200 -= f;

                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }

        return false;
    }

    private void guardarMonedasUsuario() {
        while (!monedasUsuario.esta_vacia()) {
            int moneda = monedasUsuario.desapilar();

            if (moneda == 5) {
                monedas5.apilar(moneda);
                cantidad5++;
            } else if (moneda == 10) {
                monedas10.apilar(moneda);
                cantidad10++;
            } else if (moneda == 20) {
                monedas20.apilar(moneda);
                cantidad20++;
            } else if (moneda == 50) {
                monedas50.apilar(moneda);
                cantidad50++;
            } else if (moneda == 100) {
                monedas100.apilar(moneda);
                cantidad100++;
            } else if (moneda == 200) {
                monedas200.apilar(moneda);
                cantidad200++;
            }
        }

        pendientes5 = 0;
        pendientes10 = 0;
        pendientes20 = 0;
        pendientes50 = 0;
        pendientes100 = 0;
        pendientes200 = 0;
    }

    public boolean comprar(int codigo) {
        canal canalBuscado = canales.buscar(codigo);

        if (canalBuscado == null) {
            System.out.println("El canal no existe.");
            return false;
        }

        if (canalBuscado.estaAgotado()) {
            System.out.println("El canal esta agotado.");
            return false;
        }

        if (saldo < canalBuscado.getPrecio()) {
            System.out.println("Saldo insuficiente.");
            return false;
        }

        int cambio = saldo - canalBuscado.getPrecio();

        if (!hayCambio(cambio)) {
            System.out.println("La maquina no dispone del cambio exacto.");
            return false;
        }

        devolverCambio(cambio);

        canalBuscado.dispensar();

        guardarMonedasUsuario();

        saldo = 0;

        System.out.println("Producto dispensado: " + canalBuscado.getNombre());
        System.out.println("Precio: " + canalBuscado.getPrecio() + " centimos.");
        System.out.println("Cambio devuelto: " + cambio + " centimos.");

        return true;
    }
}
