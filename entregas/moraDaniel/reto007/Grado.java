public class Grado {

    private static final int MAX_ASIGNATURAS = 80;
    private static final int MAX_REQUISITOS = 60;
    private static final String SANGRIA = "    ";

    private final String nombre;
    private final Lista<Curso> cursos = new Lista<>();
    private final Asignatura[] asignaturas = new Asignatura[MAX_ASIGNATURAS];
    private int cantidadAsignaturas = 0;
    private final Requisito[] requisitos = new Requisito[MAX_REQUISITOS];
    private int cantidadRequisitos = 0;

    public Grado(String nombre) {
        this.nombre = nombre;
    }

    public Curso agregarCurso(int numeroCurso) {
        Curso curso = new Curso(numeroCurso);
        cursos.insertar(curso);
        return curso;
    }

    public Asignatura agregarAsignatura(Semestre semestre, String codigo, String nombreAsignatura, int creditos, String tipo) {
        Asignatura asignatura = new Asignatura(codigo, nombreAsignatura, creditos, tipo);
        registrarAsignatura(asignatura);
        semestre.agregarAsignatura(asignatura);
        return asignatura;
    }

    public Asignatura agregarHuecoOptativo(Semestre semestre, String codigo, String nombreHueco, int creditos) {
        return agregarAsignatura(semestre, codigo, nombreHueco, creditos, Asignatura.HUECO_OPTATIVO);
    }

    public Asignatura agregarOpcion(Asignatura hueco, String codigo, String nombreOpcion) {
        Asignatura opcion = new Asignatura(codigo, nombreOpcion, hueco);
        registrarAsignatura(opcion);
        hueco.agregarOpcion(opcion);
        return opcion;
    }

    private void registrarAsignatura(Asignatura asignatura) {
        assert cantidadAsignaturas < MAX_ASIGNATURAS : "el grado no admite más asignaturas";
        asignaturas[cantidadAsignaturas] = asignatura;
        cantidadAsignaturas++;
    }

    public void agregarRequisito(String codigoPrevia, String codigoPosterior, boolean esObligatorio) {
        Asignatura previa = buscarAsignatura(codigoPrevia);
        Asignatura posterior = buscarAsignatura(codigoPosterior);
        assert previa != null && posterior != null : "requisito con un código que no está en el grado";
        Requisito requisito = new Requisito(previa, posterior, esObligatorio);
        requisitos[cantidadRequisitos] = requisito;
        cantidadRequisitos++;
        previa.agregarRequisito(requisito);
        posterior.agregarRequisito(requisito);
    }

    public Asignatura buscarAsignatura(String codigo) {
        for (int posicion = 0; posicion < cantidadAsignaturas; posicion++) {
            if (asignaturas[posicion].getCodigo().equals(codigo)) {
                return asignaturas[posicion];
            }
        }
        return null;
    }

    private int buscarPosicion(Asignatura asignatura) {
        for (int posicion = 0; posicion < cantidadAsignaturas; posicion++) {
            if (asignaturas[posicion] == asignatura) {
                return posicion;
            }
        }
        return -1;
    }

    public int calcularCreditos() {
        int creditos = 0;
        for (int posicion = 0; posicion < cursos.contarElementos(); posicion++) {
            creditos = creditos + cursos.getElemento(posicion).calcularCreditos();
        }
        return creditos;
    }

    public Lista<Asignatura> buscarAfectadas(Asignatura origen, boolean soloObligatorios) {
        Lista<Asignatura> afectadas = new Lista<>();
        boolean[] visitadas = new boolean[cantidadAsignaturas];
        Pila<Asignatura> porExplorar = new Pila<>();
        visitadas[buscarPosicion(origen)] = true;
        porExplorar.apilar(origen);
        while (!porExplorar.estaVacia()) {
            Asignatura actual = porExplorar.desapilar();
            for (int posicion = 0; posicion < actual.contarRequisitos(); posicion++) {
                Requisito requisito = actual.getRequisito(posicion);
                boolean sePuedeSeguir = requisito.saleDe(actual) && (requisito.esObligatorio() || !soloObligatorios);
                if (sePuedeSeguir) {
                    Asignatura siguiente = requisito.getPosterior();
                    int posicionSiguiente = buscarPosicion(siguiente);
                    if (!visitadas[posicionSiguiente]) {
                        visitadas[posicionSiguiente] = true;
                        porExplorar.apilar(siguiente);
                        afectadas.insertar(siguiente);
                    }
                }
            }
        }
        return afectadas;
    }

    public Lista<Requisito> buscarCadena(Asignatura origen, Asignatura destino) {
        Requisito[] llegadaPor = new Requisito[cantidadAsignaturas];
        boolean[] visitadas = new boolean[cantidadAsignaturas];
        Pila<Asignatura> porExplorar = new Pila<>();
        visitadas[buscarPosicion(origen)] = true;
        porExplorar.apilar(origen);
        boolean encontrado = false;
        while (!porExplorar.estaVacia() && !encontrado) {
            Asignatura actual = porExplorar.desapilar();
            for (int posicion = 0; posicion < actual.contarRequisitos() && !encontrado; posicion++) {
                Requisito requisito = actual.getRequisito(posicion);
                if (requisito.saleDe(actual)) {
                    Asignatura siguiente = requisito.getPosterior();
                    int posicionSiguiente = buscarPosicion(siguiente);
                    if (!visitadas[posicionSiguiente]) {
                        visitadas[posicionSiguiente] = true;
                        llegadaPor[posicionSiguiente] = requisito;
                        porExplorar.apilar(siguiente);
                        encontrado = siguiente == destino;
                    }
                }
            }
        }
        Lista<Requisito> cadena = new Lista<>();
        if (!encontrado) {
            return cadena;
        }
        Pila<Requisito> alReves = new Pila<>();
        Asignatura actual = destino;
        while (actual != origen) {
            Requisito requisito = llegadaPor[buscarPosicion(actual)];
            alReves.apilar(requisito);
            actual = requisito.getPrevia();
        }
        while (!alReves.estaVacia()) {
            cadena.insertar(alReves.desapilar());
        }
        return cadena;
    }

    public String pintar(Expediente expediente) {
        StringBuilder dibujo = new StringBuilder();
        dibujo.append(nombre).append(" (").append(calcularCreditos()).append(" ECTS)\n");
        for (int posicionCurso = 0; posicionCurso < cursos.contarElementos(); posicionCurso++) {
            Curso curso = cursos.getElemento(posicionCurso);
            dibujo.append(SANGRIA).append(curso).append(" (").append(curso.calcularCreditos()).append(" ECTS)\n");
            Lista<Semestre> semestres = curso.getSemestres();
            for (int posicionSemestre = 0; posicionSemestre < semestres.contarElementos(); posicionSemestre++) {
                Semestre semestre = semestres.getElemento(posicionSemestre);
                dibujo.append(SANGRIA.repeat(2)).append(semestre).append(" (").append(semestre.calcularCreditos()).append(" ECTS)\n");
                Lista<Asignatura> asignaturasDelSemestre = semestre.getAsignaturas();
                for (int posicionAsignatura = 0; posicionAsignatura < asignaturasDelSemestre.contarElementos(); posicionAsignatura++) {
                    Asignatura asignatura = asignaturasDelSemestre.getElemento(posicionAsignatura);
                    pintarAsignatura(dibujo, asignatura, 3, expediente);
                    Lista<Asignatura> opciones = asignatura.getOpciones();
                    for (int posicionOpcion = 0; posicionOpcion < opciones.contarElementos(); posicionOpcion++) {
                        pintarAsignatura(dibujo, opciones.getElemento(posicionOpcion), 4, expediente);
                    }
                }
            }
        }
        return dibujo.toString();
    }

    private void pintarAsignatura(StringBuilder dibujo, Asignatura asignatura, int profundidad, Expediente expediente) {
        dibujo.append(SANGRIA.repeat(profundidad));
        if (expediente != null && !asignatura.esHuecoOptativo()) {
            dibujo.append(expediente.getMarca(asignatura)).append(" ");
        }
        dibujo.append(asignatura).append(" (").append(asignatura.getCreditos()).append(" ECTS)\n");
    }

    public String getNombre() {
        return nombre;
    }

    public Lista<Curso> getCursos() {
        return cursos;
    }

    public int contarAsignaturas() {
        return cantidadAsignaturas;
    }

    public int contarRequisitos() {
        return cantidadRequisitos;
    }
}
