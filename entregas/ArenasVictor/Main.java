public class Main {
    public static void main(String[] args) {
        pantallaDeCanales();
        ventaNormal();
        ordenDeReposicion();
        saldoInsuficiente();
        canalAgotado();
        codigoInexistente();
        sinMonedasParaElCambio();
        cambioQueFallaConMonedaMayor();
        tuboLleno();
        cancelarAMitad();
    }

    private static Maquina maquinaDePrueba() {
        Maquina maquina = new Maquina(3);
        maquina.instalarCanal(33, "Agua", 80);
        maquina.instalarCanal(12, "Cafe", 60);
        maquina.instalarCanal(43, "Chocolatina", 130);
        maquina.instalarCanal(23, "Chicle", 40);
        maquina.reponer(33, 3, 1);
        maquina.reponer(43, 2, 1);
        maquina.reponer(23, 2, 1);
        maquina.cargarTubo(20, 2);
        maquina.cargarTubo(10, 2);
        return maquina;
    }

    private static void pantallaDeCanales() {
        titulo("PANTALLA - CANALES EN ORDEN DE CODIGO (RECORRIDO DEL ARBOL)");
        maquinaDePrueba().mostrarCanales();
    }

    private static void ventaNormal() {
        titulo("VENTA NORMAL - Agua (80c) pagando con 1€");
        Maquina maquina = maquinaDePrueba();
        maquina.mostrarTubos();
        maquina.insertar(100);
        maquina.seleccionar(33);
        maquina.mostrarTubos();
    }

    private static void ordenDeReposicion() {
        titulo("REPOSICION - Lo repuesto ayer sale antes que lo de hoy");
        Maquina maquina = new Maquina(10);
        maquina.instalarCanal(33, "Agua", 80);
        maquina.reponer(33, 1, 1);
        maquina.reponer(33, 1, 2);
        for (int i = 0; i < 2; i++) {
            maquina.insertar(50);
            maquina.insertar(20);
            maquina.insertar(10);
            maquina.seleccionar(33);
        }
    }

    private static void saldoInsuficiente() {
        titulo("CASO 1 - SALDO INSUFICIENTE - Se pide mas dinero y el saldo se conserva");
        Maquina maquina = maquinaDePrueba();
        maquina.insertar(50);
        maquina.seleccionar(33);
        maquina.insertar(50);
        maquina.seleccionar(33);
    }

    private static void canalAgotado() {
        titulo("CASO 2 - CANAL AGOTADO - No se dispensa nada y el saldo se conserva");
        Maquina maquina = maquinaDePrueba();
        maquina.insertar(100);
        maquina.seleccionar(12);
        maquina.seleccionar(33);
    }

    private static void codigoInexistente() {
        titulo("CASO 3 - CODIGO INEXISTENTE - El saldo no se pierde");
        Maquina maquina = maquinaDePrueba();
        maquina.insertar(100);
        maquina.seleccionar(99);
        maquina.cancelar();
    }

    private static void sinMonedasParaElCambio() {
        titulo("CASO 4 - SIN MONEDAS PARA EL CAMBIO - No se vende y se devuelve lo insertado");
        Maquina maquina = new Maquina(3);
        maquina.instalarCanal(33, "Agua", 80);
        maquina.reponer(33, 1, 1);
        maquina.mostrarTubos();
        maquina.insertar(200);
        maquina.seleccionar(33);
        maquina.mostrarTubos();
    }

    private static void cambioQueFallaConMonedaMayor() {
        titulo("2THINK - Cambio de 60c con 50c:[1] y 20c:[3]: la moneda mayor primero no llega");
        Maquina maquina = new Maquina(3);
        maquina.instalarCanal(23, "Chicle", 40);
        maquina.reponer(23, 1, 1);
        maquina.cargarTubo(50, 1);
        maquina.cargarTubo(20, 3);
        maquina.mostrarTubos();
        maquina.insertar(100);
        maquina.seleccionar(23);
    }

    private static void tuboLleno() {
        titulo("CASO 5 - TUBO LLENO - La moneda que sobra va al cajon y no sirve para cambio");
        Maquina maquina = new Maquina(1);
        maquina.instalarCanal(31, "Galletas", 100);
        maquina.instalarCanal(14, "Caramelos", 50);
        maquina.reponer(31, 1, 1);
        maquina.reponer(14, 2, 1);
        maquina.cargarTubo(50, 1);
        maquina.mostrarTubos();
        maquina.insertar(50);
        maquina.insertar(50);
        maquina.seleccionar(31);
        maquina.mostrarTubos();
        maquina.insertar(100);
        maquina.seleccionar(14);
        maquina.mostrarTubos();
        maquina.insertar(100);
        maquina.seleccionar(14);
        maquina.mostrarTubos();
    }

    private static void cancelarAMitad() {
        titulo("CASO 6 - CANCELAR A MITAD - Se devuelven las mismas monedas insertadas");
        Maquina maquina = maquinaDePrueba();
        maquina.insertar(20);
        maquina.insertar(50);
        maquina.insertar(10);
        maquina.cancelar();
        maquina.mostrarTubos();
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println(texto);
        System.out.println("- - - - - - - - - - - - - - - - - - - - - - - - - - - - - -");
    }
}

class Maquina {
    static int[] valoresMonedas = { 200, 100, 50, 20, 10, 5 };

    private ArbolCanales canales;
    private Lista<TuboMonedas> tubos;
    private Pila<Integer> monedasInsertadas;
    private int saldo;
    private int cajonRecaudacion;

    public Maquina(int capacidadTubos) {
        canales = new ArbolCanales();
        tubos = new Lista<>();
        for (int valor : valoresMonedas) {
            tubos.agregar(new TuboMonedas(valor, capacidadTubos));
        }
        monedasInsertadas = new Pila<>();
        saldo = 0;
        cajonRecaudacion = 0;
    }

    public void instalarCanal(int codigo, String producto, int precio) {
        canales.insertar(new Canal(codigo, producto, precio));
    }

    public void reponer(int codigo, int cantidad, int dia) {
        Canal canal = canales.buscar(codigo);
        assert canal != null : "No existe el canal " + codigo;
        canal.reponer(cantidad, dia);
    }

    public void cargarTubo(int valor, int cantidad) {
        TuboMonedas tubo = buscarTubo(valor);
        for (int i = 0; i < cantidad; i++) {
            tubo.guardar();
        }
    }

    public void insertar(int moneda) {
        if (!esMonedaValida(moneda)) {
            pantalla("Moneda de " + euros(moneda) + " no aceptada: sale por la devolucion");
            return;
        }
        monedasInsertadas.apilar(moneda);
        saldo += moneda;
        pantalla("Saldo: " + euros(saldo));
    }

    public void cancelar() {
        if (monedasInsertadas.estaVacia()) {
            pantalla("No hay nada que devolver");
            return;
        }
        devolverInsertadas();
    }

    public void seleccionar(int codigo) {
        Canal canal = canales.buscar(codigo);
        if (canal == null) {
            pantalla("El codigo " + codigo + " no existe. Saldo conservado: " + euros(saldo));
            return;
        }

        if (canal.estaAgotado()) {
            pantalla(canal.getProducto() + " (" + codigo + ") agotado. Saldo conservado: " + euros(saldo));
            return;
        }

        if (saldo < canal.getPrecio()) {
            pantalla(canal.getProducto() + " cuesta " + euros(canal.getPrecio())
                    + ". Faltan " + euros(canal.getPrecio() - saldo));
            return;
        }

        int cambio = saldo - canal.getPrecio();
        if (!puedeDarCambio(cambio)) {
            pantalla("No hay cambio para " + euros(cambio) + ". Use importe exacto");
            devolverInsertadas();
            return;
        }

        vender(canal, cambio);
    }

    private void vender(Canal canal, int cambio) {
        Unidad unidad = canal.vender();
        pantalla("Dispensado: " + unidad);
        pagarCambio(cambio);
        guardarInsertadas();
        saldo = 0;
    }

    private int[] repartirCambio(int cambio) {
        int[] usadas = new int[tubos.tamaño()];
        int restante = cambio;
        for (int i = 0; i < tubos.tamaño(); i++) {
            TuboMonedas tubo = tubos.obtener(i);
            usadas[i] = Math.min(restante / tubo.getValor(), tubo.cantidad());
            restante -= usadas[i] * tubo.getValor();
        }
        return usadas;
    }

    private boolean puedeDarCambio(int cambio) {
        int[] usadas = repartirCambio(cambio);
        int pagado = 0;
        for (int i = 0; i < tubos.tamaño(); i++) {
            pagado += usadas[i] * tubos.obtener(i).getValor();
        }
        return pagado == cambio;
    }

    private void pagarCambio(int cambio) {
        if (cambio == 0) {
            pantalla("Pago exacto: no hay cambio que devolver");
            return;
        }
        int[] usadas = repartirCambio(cambio);
        String monedas = "";
        for (int i = 0; i < tubos.tamaño(); i++) {
            TuboMonedas tubo = tubos.obtener(i);
            for (int j = 0; j < usadas[i]; j++) {
                monedas += euros(tubo.sacar()) + " ";
            }
        }
        pantalla("Cambio " + euros(cambio) + ": " + monedas.trim());
    }

    private void guardarInsertadas() {
        while (!monedasInsertadas.estaVacia()) {
            int moneda = monedasInsertadas.desapilar();
            TuboMonedas tubo = buscarTubo(moneda);
            if (tubo.estaLleno()) {
                cajonRecaudacion += moneda;
                pantalla("Tubo de " + euros(moneda) + " lleno: la moneda va al cajon de recaudacion");
            } else {
                tubo.guardar();
            }
        }
    }

    private void devolverInsertadas() {
        String monedas = "";
        while (!monedasInsertadas.estaVacia()) {
            monedas += euros(monedasInsertadas.desapilar()) + " ";
        }
        pantalla("Devueltas: " + monedas.trim());
        saldo = 0;
    }

    private TuboMonedas buscarTubo(int valor) {
        for (int i = 0; i < tubos.tamaño(); i++) {
            if (tubos.obtener(i).getValor() == valor) {
                return tubos.obtener(i);
            }
        }
        assert false : "No hay tubo para " + valor;
        return null;
    }

    private boolean esMonedaValida(int moneda) {
        for (int valor : valoresMonedas) {
            if (valor == moneda) {
                return true;
            }
        }
        return false;
    }

    public void mostrarCanales() {
        Lista<Canal> enOrden = canales.canalesEnOrden();
        for (int i = 0; i < enOrden.tamaño(); i++) {
            Canal canal = enOrden.obtener(i);
            System.out.println("Canal " + canal.getCodigo() + " - " + canal.getProducto()
                    + " - " + euros(canal.getPrecio()) + " - Quedan: " + canal.quedan());
        }
    }

    public void mostrarTubos() {
        for (int i = 0; i < tubos.tamaño(); i++) {
            TuboMonedas tubo = tubos.obtener(i);
            System.out.print(euros(tubo.getValor()) + ":[" + tubo.cantidad() + "]");
            System.out.print(" | ");
        }
        System.out.println("Cajon: " + euros(cajonRecaudacion));
    }

    private void pantalla(String mensaje) {
        System.out.println("  PANTALLA > " + mensaje);
    }

    public static String euros(int centimos) {
        if (centimos < 100) {
            return centimos + "c";
        }
        return (centimos / 100) + "," + String.format("%02d", centimos % 100) + "€";
    }
}

class Canal {
    private int codigo;
    private String producto;
    private int precio;
    private Cola<Unidad> unidades;

    public Canal(int codigo, String producto, int precio) {
        this.codigo = codigo;
        this.producto = producto;
        this.precio = precio;
        unidades = new Cola<>();
    }

    public void reponer(int cantidad, int dia) {
        for (int i = 0; i < cantidad; i++) {
            unidades.encolar(new Unidad(producto, dia));
        }
    }

    public Unidad vender() {
        assert !estaAgotado() : "No se puede vender de un canal agotado";
        return unidades.desencolar();
    }

    public boolean estaAgotado() {
        return unidades.estaVacia();
    }

    public int getCodigo() {
        return codigo;
    }

    public String getProducto() {
        return producto;
    }

    public int getPrecio() {
        return precio;
    }

    public int quedan() {
        return unidades.tamaño();
    }
}

class Unidad {
    private String producto;
    private int diaReposicion;

    public Unidad(String producto, int diaReposicion) {
        this.producto = producto;
        this.diaReposicion = diaReposicion;
    }

    public String toString() {
        return producto + " (repuesta el dia " + diaReposicion + ")";
    }
}

class TuboMonedas {
    private int valor;
    private int capacidad;
    private Pila<Integer> monedas;

    public TuboMonedas(int valor, int capacidad) {
        this.valor = valor;
        this.capacidad = capacidad;
        monedas = new Pila<>();
    }

    public void guardar() {
        assert !estaLleno() : "El tubo de " + valor + " esta lleno";
        monedas.apilar(valor);
    }

    public int sacar() {
        assert !monedas.estaVacia() : "El tubo de " + valor + " esta vacio";
        return monedas.desapilar();
    }

    public boolean estaLleno() {
        return monedas.tamaño() == capacidad;
    }

    public int huecos() {
        return capacidad - monedas.tamaño();
    }

    public int cantidad() {
        return monedas.tamaño();
    }

    public int getValor() {
        return valor;
    }
}

class ArbolCanales {
    private NodoArbol raiz;

    public ArbolCanales() {
        raiz = null;
    }

    public void insertar(Canal canal) {
        assert buscar(canal.getCodigo()) == null : "Ya existe un canal con ese codigo";
        NodoArbol nuevo = new NodoArbol(canal);
        if (raiz == null) {
            raiz = nuevo;
            return;
        }
        NodoArbol actual = raiz;
        while (true) {
            if (canal.getCodigo() < actual.getCanal().getCodigo()) {
                if (actual.getIzquierdo() == null) {
                    actual.setIzquierdo(nuevo);
                    return;
                }
                actual = actual.getIzquierdo();
            } else {
                if (actual.getDerecho() == null) {
                    actual.setDerecho(nuevo);
                    return;
                }
                actual = actual.getDerecho();
            }
        }
    }

    public Canal buscar(int codigo) {
        NodoArbol actual = raiz;
        while (actual != null) {
            int codigoActual = actual.getCanal().getCodigo();
            if (codigo == codigoActual) {
                return actual.getCanal();
            }
            if (codigo < codigoActual) {
                actual = actual.getIzquierdo();
            } else {
                actual = actual.getDerecho();
            }
        }
        return null;
    }

    public Lista<Canal> canalesEnOrden() {
        Lista<Canal> enOrden = new Lista<>();
        Pila<NodoArbol> pendientes = new Pila<>();
        NodoArbol actual = raiz;
        while (actual != null || !pendientes.estaVacia()) {
            while (actual != null) {
                pendientes.apilar(actual);
                actual = actual.getIzquierdo();
            }
            actual = pendientes.desapilar();
            enOrden.agregar(actual.getCanal());
            actual = actual.getDerecho();
        }
        return enOrden;
    }
}

class NodoArbol {
    private Canal canal;
    private NodoArbol izquierdo;
    private NodoArbol derecho;

    public NodoArbol(Canal canal) {
        this.canal = canal;
        izquierdo = null;
        derecho = null;
    }

    public Canal getCanal() {
        return canal;
    }

    public NodoArbol getIzquierdo() {
        return izquierdo;
    }

    public NodoArbol getDerecho() {
        return derecho;
    }

    public void setIzquierdo(NodoArbol izquierdo) {
        this.izquierdo = izquierdo;
    }

    public void setDerecho(NodoArbol derecho) {
        this.derecho = derecho;
    }
}

class Lista<T> {
    private Nodo<T> primero;
    private Nodo<T> ultimo;
    private int tamaño;

    public Lista() {
        primero = null;
        ultimo = null;
        tamaño = 0;
    }

    public void agregar(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor, null);
        if (estaVacia()) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamaño++;
    }

    public T obtener(int posicion) {
        assert posicion >= 0 && posicion < tamaño : "Posicion fuera de la lista";
        Nodo<T> actual = primero;
        for (int i = 0; i < posicion; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getValor();
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public int tamaño() {
        return tamaño;
    }
}

class Pila<T> {
    private Nodo<T> cima;
    private int tamaño;

    public Pila() {
        cima = null;
        tamaño = 0;
    }

    public void apilar(T valor) {
        cima = new Nodo<>(valor, cima);
        tamaño++;
    }

    public T desapilar() {
        assert !estaVacia() : "No es posible desapilar una pila vacia";
        T valor = cima.getValor();
        cima = cima.getSiguiente();
        tamaño--;
        return valor;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int tamaño() {
        return tamaño;
    }
}

class Cola<T> {
    private Nodo<T> frente;
    private Nodo<T> fin;
    private int tamaño;

    public Cola() {
        frente = null;
        fin = null;
        tamaño = 0;
    }

    public void encolar(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor, null);
        if (estaVacia()) {
            frente = nuevo;
        } else {
            fin.setSiguiente(nuevo);
        }
        fin = nuevo;
        tamaño++;
    }

    public T desencolar() {
        assert !estaVacia() : "No es posible desencolar una cola vacia";
        T valor = frente.getValor();
        frente = frente.getSiguiente();
        if (frente == null) {
            fin = null;
        }
        tamaño--;
        return valor;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int tamaño() {
        return tamaño;
    }
}

class Nodo<T> {
    private T valor;
    private Nodo<T> siguiente;

    public Nodo(T valor, Nodo<T> siguiente) {
        this.valor = valor;
        this.siguiente = siguiente;
    }

    public T getValor() {
        return valor;
    }

    public Nodo<T> getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo<T> siguiente) {
        this.siguiente = siguiente;
    }
}
