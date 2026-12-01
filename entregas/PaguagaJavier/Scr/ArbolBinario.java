public class ArbolBinario {
    private NodoArbol raiz;

    public ArbolBinario() {
        this.raiz = null;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    public NodoArbol obtenerRaiz() {
        return raiz;
    }

    public void establecerRaiz(NodoArbol raiz) {
        this.raiz = raiz;
    }

    public Lista recorrerPreorden() {
        Lista resultado = new Lista();
        if (raiz == null) {
            return resultado;
        }
        Pila pilaNodos = new Pila();
        pilaNodos.apilar(raiz);
        while (!pilaNodos.estaVacia()) {
            NodoArbol nodoActual = (NodoArbol) pilaNodos.desapilar();
            resultado.agregarAlFinal(nodoActual.obtenerDato());
            if (nodoActual.obtenerDerecho() != null) {
                pilaNodos.apilar(nodoActual.obtenerDerecho());
            }
            if (nodoActual.obtenerIzquierdo() != null) {
                pilaNodos.apilar(nodoActual.obtenerIzquierdo());
            }
        }
        return resultado;
    }

    public Lista recorrerInorden() {
        Lista resultado = new Lista();
        Pila pilaNodos = new Pila();
        NodoArbol nodoActual = raiz;
        while (nodoActual != null || !pilaNodos.estaVacia()) {
            while (nodoActual != null) {
                pilaNodos.apilar(nodoActual);
                nodoActual = nodoActual.obtenerIzquierdo();
            }
            nodoActual = (NodoArbol) pilaNodos.desapilar();
            resultado.agregarAlFinal(nodoActual.obtenerDato());
            nodoActual = nodoActual.obtenerDerecho();
        }
        return resultado;
    }

    public Lista recorrerPostorden() {
        Lista resultado = new Lista();
        if (raiz == null) {
            return resultado;
        }
        Pila pilaEntrada = new Pila();
        Pila pilaSalida = new Pila();
        pilaEntrada.apilar(raiz);
        while (!pilaEntrada.estaVacia()) {
            NodoArbol nodoActual = (NodoArbol) pilaEntrada.desapilar();
            pilaSalida.apilar(nodoActual);
            if (nodoActual.obtenerIzquierdo() != null) {
                pilaEntrada.apilar(nodoActual.obtenerIzquierdo());
            }
            if (nodoActual.obtenerDerecho() != null) {
                pilaEntrada.apilar(nodoActual.obtenerDerecho());
            }
        }
        while (!pilaSalida.estaVacia()) {
            NodoArbol nodoExtraido = (NodoArbol) pilaSalida.desapilar();
            resultado.agregarAlFinal(nodoExtraido.obtenerDato());
        }
        return resultado;
    }
}