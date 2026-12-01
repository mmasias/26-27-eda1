import java.util.Scanner;

public class MaquinaExpendedora {
    static final int[] VALORES = {5, 10, 20, 50, 100, 200};

    static class Producto {
        String nombre;
        int precio;

        Producto(String nombre, int precio) {
            this.nombre = nombre;
            this.precio = precio;
        }
    }

    static class Nodo<T> {
        T dato;
        Nodo<T> sig;

        Nodo(T dato) {
            this.dato = dato;
        }
    }

    static class ListaCanales {
        Nodo<Canal> inicio;

        void agregar(Canal c) {
            Nodo<Canal> n = new Nodo<>(c);
            if (inicio == null) {
                inicio = n;
            } else {
                Nodo<Canal> p = inicio;
                while (p.sig != null) {
                    p = p.sig;
                }
                p.sig = n;
            }
        }

        Canal buscar(int codigo) {
            for (Nodo<Canal> p = inicio; p != null; p = p.sig) {
                if (p.dato.codigo == codigo) {
                    return p.dato;
                }
            }
            return null;
        }

        void mostrar() {
            System.out.println("\n--- PRODUCTOS DISPONIBLES ---");
            for (Nodo<Canal> p = inicio; p != null; p = p.sig) {
                Canal c = p.dato;
                Producto producto = c.productos.primero();

                if (producto == null) {
                    System.out.println("Canal " + c.codigo + ": AGOTADO");
                } else {
                    System.out.println("Canal " + c.codigo + ": "
                            + producto.nombre + " - " + dinero(producto.precio)
                            + " (unidades: " + c.productos.tamano() + ")");
                }
            }
        }
    }

    static class ColaProductos {
        Nodo<Producto> frente, fin;

        void encolar(Producto p) {
            Nodo<Producto> n = new Nodo<>(p);
            if (fin == null) {
                frente = n;
            } else {
                fin.sig = n;
            }
            fin = n;
        }

        Producto desencolar() {
            if (frente == null) {
                return null;
            }
            Producto p = frente.dato;
            frente = frente.sig;
            if (frente == null) {
                fin = null;
            }
            return p;
        }

        boolean vacia() {
            return frente == null;
        }

        Producto primero() {
            return frente == null ? null : frente.dato;
        }

        int tamano() {
            int total = 0;
            for (Nodo<Producto> p = frente; p != null; p = p.sig) {
                total++;
            }
            return total;
        }
    }

    static class Canal {
        int codigo;
        ColaProductos productos = new ColaProductos();

        Canal(int codigo) {
            this.codigo = codigo;
        }

        void reponer(Producto p) {
            productos.encolar(p);
        }
    }

    static class PilaMonedas {
        Nodo<Integer> cima;

        void apilar(int moneda) {
            Nodo<Integer> n = new Nodo<>(moneda);
            n.sig = cima;
            cima = n;
        }

        int desapilar() {
            if (cima == null) {
                return 0;
            }
            int m = cima.dato;
            cima = cima.sig;
            return m;
        }

        boolean vacia() {
            return cima == null;
        }

        int contar(int valor) {
            int total = 0;
            for (Nodo<Integer> p = cima; p != null; p = p.sig) {
                if (p.dato == valor) {
                    total++;
                }
            }
            return total;
        }
    }

    static class TuboMonedas {
        int valor, cantidad, capacidad;

        TuboMonedas(int valor, int capacidad, int iniciales) {
            this.valor = valor;
            this.capacidad = capacidad;
            this.cantidad = iniciales;
        }

        boolean llenoCon(int pendientes) {
            return cantidad + pendientes >= capacidad;
        }
    }

    static class Maquina {
        ListaCanales canales = new ListaCanales();
        TuboMonedas[] tubos = new TuboMonedas[VALORES.length];
        PilaMonedas monedas = new PilaMonedas();
        int saldo;

        Maquina(int capacidad, int iniciales) {
            for (int i = 0; i < VALORES.length; i++) {
                tubos[i] = new TuboMonedas(VALORES[i], capacidad, iniciales);
            }
        }

        Maquina(int capacidad, int[] iniciales) {
            for (int i = 0; i < VALORES.length; i++) {
                tubos[i] = new TuboMonedas(VALORES[i], capacidad, iniciales[i]);
            }
        }

        void agregarCanal(Canal c) {
            canales.agregar(c);
        }

        boolean insertarMoneda(int valor) {
            int i = indice(valor);

            if (i < 0 || tubos[i].llenoCon(monedas.contar(valor))) {
                System.out.println("Moneda rechazada: " + dinero(valor)
                        + " (valor no admitido o tubo lleno).");
                return false;
            }

            monedas.apilar(valor);
            saldo += valor;
            System.out.println("Moneda aceptada. Saldo actual: " + dinero(saldo));
            return true;
        }

        int indice(int valor) {
            for (int i = 0; i < VALORES.length; i++) {
                if (VALORES[i] == valor) {
                    return i;
                }
            }
            return -1;
        }

        void cancelar() {
            if (monedas.vacia()) {
                System.out.println("No hay dinero que devolver.");
                return;
            }

            System.out.print("Operacion cancelada. Se devuelven las monedas: ");
            boolean primero = true;

            while (!monedas.vacia()) {
                if (!primero) {
                    System.out.print(" + ");
                }
                System.out.print(dinero(monedas.desapilar()));
                primero = false;
            }

            System.out.println(" = " + dinero(saldo));
            saldo = 0;
        }

        void seleccionar(int codigo) {
            Canal c = canales.buscar(codigo);

            if (c == null) {
                System.out.println("Ese codigo no existe. Se conserva el saldo.");
                return;
            }

            if (c.productos.vacia()) {
                System.out.println("Ese canal esta agotado. Se conserva el saldo.");
                return;
            }

            Producto producto = c.productos.primero();

            if (saldo < producto.precio) {
                System.out.println("Saldo insuficiente. Precio: "
                        + dinero(producto.precio) + ". Te falta: "
                        + dinero(producto.precio - saldo));
                return;
            }

            int cambio = saldo - producto.precio;
            int[] devolver = calcularCambio(cambio);

            if (devolver == null) {
                System.out.println("La maquina no dispone de cambio exacto.");
                System.out.println("Se rechaza la venta.");
                cancelar();
                return;
            }

            Producto vendido = c.productos.desencolar();

            for (int i = 0; i < tubos.length; i++) {
                tubos[i].cantidad -= devolver[i];
                tubos[i].cantidad += monedas.contar(VALORES[i]);
            }

            while (!monedas.vacia()) {
                monedas.desapilar();
            }

            saldo = 0;

            System.out.println("Producto dispensado: " + vendido.nombre
                    + " (canal " + codigo + ").");
            if (cambio == 0) {
                System.out.println("No hay cambio que devolver.");
            } else {
                System.out.println("Cambio devuelto: " + dinero(cambio));
                System.out.println("Monedas devueltas:");
                for (int i = VALORES.length - 1; i >= 0; i--) {
                    if (devolver[i] > 0) {
                        System.out.println("  " + devolver[i] + " x "
                                + dinero(VALORES[i]));
                    }
                }
            }
        }

        int[] calcularCambio(int cantidad) {
            if (cantidad == 0) {
                return new int[VALORES.length];
            }

            int totalMonedas = 0;
            for (TuboMonedas t : tubos) {
                totalMonedas += t.cantidad;
            }

            int[] monedasDisponibles = new int[totalMonedas];
            int k = 0;

            for (TuboMonedas t : tubos) {
                for (int j = 0; j < t.cantidad; j++) {
                    monedasDisponibles[k++] = t.valor;
                }
            }

            boolean[][] dp = new boolean[totalMonedas + 1][cantidad + 1];
            dp[0][0] = true;

            for (int i = 1; i <= totalMonedas; i++) {
                int v = monedasDisponibles[i - 1];
                for (int s = 0; s <= cantidad; s++) {
                    dp[i][s] = dp[i - 1][s]
                            || (s >= v && dp[i - 1][s - v]);
                }
            }

            if (!dp[totalMonedas][cantidad]) {
                return null;
            }

            int[] resultado = new int[VALORES.length];
            int suma = cantidad;

            for (int i = totalMonedas; i > 0 && suma > 0; i--) {
                int v = monedasDisponibles[i - 1];
                if (!dp[i - 1][suma]) {
                    resultado[indice(v)]++;
                    suma -= v;
                }
            }

            return resultado;
        }

        void mostrarSaldo() {
            System.out.println("Saldo introducido: " + dinero(saldo));
        }
    }

    static String dinero(int centimos) {
        return String.format(java.util.Locale.US, "%.2f euros",
                centimos / 100.0);
    }

    static Maquina crearMaquina() {

        Maquina m = new Maquina(20, 5);

        Canal c11 = new Canal(11);
        c11.reponer(new Producto("Doritos", 125));
        c11.reponer(new Producto("Doritos", 125));

        Canal c12 = new Canal(12);
        c12.reponer(new Producto("Patatas", 100));
        c12.reponer(new Producto("Patatas", 100));

        Canal c14 = new Canal(14);
        c14.reponer(new Producto("Ruffles", 150));

        Canal c21 = new Canal(21);
        c21.reponer(new Producto("KitKat", 100));
        c21.reponer(new Producto("KitKat", 100));

        Canal c23 = new Canal(23);

        Canal c31 = new Canal(31);
        c31.reponer(new Producto("Galletas", 175));

        m.agregarCanal(c11);
        m.agregarCanal(c12);
        m.agregarCanal(c14);
        m.agregarCanal(c21);
        m.agregarCanal(c23);
        m.agregarCanal(c31);

        return m;
    }

    static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();

            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Introduce un numero entero valido.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Maquina maquina = crearMaquina();
        boolean salir = false;

        System.out.println("======================================");
        System.out.println("     MAQUINA EXPENDEDORA - PLANTA -2");
        System.out.println("======================================");
        System.out.println("Introduce monedas de 5, 10, 20, 50, 100 o 200 centimos.");

        while (!salir) {
            System.out.println("\n--------------------------------------");
            maquina.mostrarSaldo();
            System.out.println("1. Introducir moneda");
            System.out.println("2. Seleccionar producto");
            System.out.println("3. Ver productos");
            System.out.println("4. Cancelar y recuperar el dinero");
            System.out.println("5. Salir");
            System.out.println("--------------------------------------");

            int opcion = leerEntero(sc, "Elige una opcion: ");

            switch (opcion) {
                case 1:
                    int moneda = leerEntero(sc,
                            "Introduce el valor en centimos (5, 10, 20, 50, 100, 200): ");
                    maquina.insertarMoneda(moneda);
                    break;

                case 2:
                    maquina.canales.mostrar();
                    int codigo = leerEntero(sc,
                            "Introduce el codigo del producto: ");
                    maquina.seleccionar(codigo);
                    break;

                case 3:
                    maquina.canales.mostrar();
                    break;

                case 4:
                    maquina.cancelar();
                    break;

                case 5:
                    if (maquina.saldo > 0) {
                        System.out.println("Antes de salir se devuelve el dinero introducido.");
                        maquina.cancelar();
                    }
                    salir = true;
                    System.out.println("Gracias por utilizar la maquina.");
                    break;

                default:
                    System.out.println("Opcion no valida. Elige del 1 al 5.");
            }
        }

        sc.close();
    }
}
