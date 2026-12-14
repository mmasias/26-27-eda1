public class Carrera {
    private static final int MAX_ASIGNATURAS = 80;

    private String nombre;
    private NodoAsignatura[] asignaturas;
    private int numAsignaturas;
    private int numConexiones;
    private int numRepeticiones;

    public Carrera(String nombre) {
        this.nombre = nombre;
        this.asignaturas = new NodoAsignatura[MAX_ASIGNATURAS];
        this.numAsignaturas = 0;
        this.numConexiones = 0;
        this.numRepeticiones = 0;
    }

    public boolean añadirAsignatura(String codigo, String nombre, int semestre, int ects, String tipo) {
        return añadir(codigo, new NodoAsignatura(codigo, nombre, semestre, ects, tipo, null, 1));
    }

    public boolean añadirOptativa(String codigo, String nombre, int semestre, String grupo) {
        return añadir(codigo, new NodoAsignatura(codigo, nombre, semestre, 6, "OP", grupo, 1));
    }

    private boolean añadir(String codigo, NodoAsignatura nodo) {
        if (buscar(codigo) != null) {
            System.out.println("✗ No se añade " + codigo + ": el código ya existe");
            return false;
        }
        return guardar(nodo);
    }

    private boolean guardar(NodoAsignatura nodo) {
        if (numAsignaturas == MAX_ASIGNATURAS) {
            System.out.println("✗ No se añade " + nodo.getEtiqueta() + ": la carrera está llena");
            return false;
        }
        asignaturas[numAsignaturas] = nodo;
        numAsignaturas++;
        return true;
    }

    public boolean conectar(String codigoPrevia, String codigoSiguiente) {
        NodoAsignatura previa = buscar(codigoPrevia);
        NodoAsignatura siguiente = buscar(codigoSiguiente);
        if (previa == null || siguiente == null) {
            System.out.println("✗ No se conecta " + codigoPrevia + " → " + codigoSiguiente + ": "
                    + (previa == null ? codigoPrevia : codigoSiguiente) + " no existe");
            return false;
        }
        if (previa == siguiente) {
            System.out.println("✗ No se conecta " + codigoPrevia + " consigo misma");
            return false;
        }
        if (previa.tieneSiguiente(siguiente)) {
            System.out.println("✗ " + codigoPrevia + " → " + codigoSiguiente + " ya estaba conectada");
            return false;
        }
        if (!previa.puedeAñadirSiguiente() || !siguiente.puedeAñadirPrevia()) {
            System.out.println("✗ No se conecta " + codigoPrevia + " → " + codigoSiguiente + ": sin espacio para más conexiones");
            return false;
        }
        previa.añadirSiguiente(siguiente);
        siguiente.añadirPrevia(previa);
        numConexiones++;
        return true;
    }

    public boolean repetir(String codigo) {
        NodoAsignatura suspendida = buscar(codigo);
        if (suspendida == null) {
            System.out.println("✗ No se repite " + codigo + ": no existe");
            return false;
        }
        if (numAsignaturas == MAX_ASIGNATURAS) {
            System.out.println("✗ No se repite " + codigo + ": la carrera está llena");
            return false;
        }
        NodoAsignatura repeticion = suspendida.crearRepeticion();
        guardar(repeticion);

        for (int i = 0; i < suspendida.getNumSiguientes(); i++) {
            NodoAsignatura siguiente = suspendida.getSiguiente(i);
            siguiente.cambiarPrevia(suspendida, repeticion);
            repeticion.añadirSiguiente(siguiente);
        }
        suspendida.vaciarSiguientes();

        suspendida.añadirSiguiente(repeticion);
        repeticion.añadirPrevia(suspendida);
        numConexiones++;
        numRepeticiones++;
        return true;
    }

    public NodoAsignatura buscar(String codigo) {
        for (int i = 0; i < numAsignaturas; i++) {
            if (asignaturas[i].getCodigo().equals(codigo) && !asignaturas[i].esRepeticion()) {
                NodoAsignatura ultimoIntento = asignaturas[i];
                while (ultimoIntento.getIntentoSiguiente() != null) {
                    ultimoIntento = ultimoIntento.getIntentoSiguiente();
                }
                return ultimoIntento;
            }
        }
        return null;
    }

    public NodoAsignatura buscarOAvisar(String codigo) {
        NodoAsignatura nodo = buscar(codigo);
        if (nodo == null) {
            System.out.println("✗ " + codigo + " no existe");
        }
        return nodo;
    }

    public int indiceDe(NodoAsignatura nodo) {
        for (int i = 0; i < numAsignaturas; i++) {
            if (asignaturas[i] == nodo) {
                return i;
            }
        }
        return -1;
    }

    public NodoAsignatura getAsignatura(int indice) {
        return asignaturas[indice];
    }

    public int getNumAsignaturas() {
        return numAsignaturas;
    }

    public int getNumConexiones() {
        return numConexiones;
    }

    public int getNumRepeticiones() {
        return numRepeticiones;
    }

    public String getNombre() {
        return nombre;
    }

    public int ultimoSemestre() {
        int ultimo = 8;
        for (int i = 0; i < numAsignaturas; i++) {
            if (asignaturas[i].getSemestre() > ultimo) {
                ultimo = asignaturas[i].getSemestre();
            }
        }
        return ultimo;
    }

    public int ectsTotales() {
        int total = 0;
        String[] gruposContados = new String[numAsignaturas];
        int numGrupos = 0;
        for (int i = 0; i < numAsignaturas; i++) {
            NodoAsignatura actual = asignaturas[i];
            if (actual.esRepeticion()) {
                continue;
            }
            if (!actual.esOptativa()) {
                total = total + actual.getEcts();
            } else if (!contiene(gruposContados, numGrupos, actual.getGrupoOptativa())) {
                gruposContados[numGrupos] = actual.getGrupoOptativa();
                numGrupos++;
                total = total + actual.getEcts();
            }
        }
        return total;
    }

    private boolean contiene(String[] textos, int cantidad, String buscado) {
        for (int i = 0; i < cantidad; i++) {
            if (textos[i].equals(buscado)) {
                return true;
            }
        }
        return false;
    }

    public int ectsRepetidos() {
        int total = 0;
        for (int i = 0; i < numAsignaturas; i++) {
            if (asignaturas[i].esRepeticion()) {
                total = total + asignaturas[i].getEcts();
            }
        }
        return total;
    }
}