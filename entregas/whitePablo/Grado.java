public class Grado {
    public static final int CURSOS = 4;
    public static final int SEMESTRES = 2;
    public static final int CREDITOS_POR_SEMESTRE = 30;
    public static final int MAX_CREDITOS_MATRICULA = 60; // supuesto del modelo

    private String nombre;
    private Semestre[][] plan;
    private Catalogo catalogo;
    private Asignatura[] porIndice;

    public Grado(String nombre, Asignatura[] ordenadasPorCodigo) {
        this.nombre = nombre;
        this.plan = new Semestre[CURSOS][SEMESTRES];
        for (int curso = 0; curso < CURSOS; curso++) {
            for (int semestre = 0; semestre < SEMESTRES; semestre++) {
                plan[curso][semestre] = new Semestre(curso + 1, semestre + 1);
            }
        }
        this.catalogo = new Catalogo();
        this.catalogo.insertarEquilibrado(ordenadasPorCodigo);

        this.porIndice = new Asignatura[ordenadasPorCodigo.length];
        for (int i = 0; i < ordenadasPorCodigo.length; i++) {
            Asignatura asignatura = ordenadasPorCodigo[i];
            asignatura.fijarIndice(i);
            porIndice[i] = asignatura;
            plan[asignatura.getCurso() - 1][asignatura.getSemestre() - 1].agregar(asignatura);
        }
        for (int curso = 0; curso < CURSOS; curso++) {
            for (int semestre = 0; semestre < SEMESTRES; semestre++) {
                assert plan[curso][semestre].creditos() == CREDITOS_POR_SEMESTRE : "El semestre " + (curso + 1) + "-" + (semestre + 1) + " no suma " + CREDITOS_POR_SEMESTRE;
            }
        }
    }

    public Asignatura buscar(int codigo) {
        return catalogo.buscar(codigo);
    }

    public int alturaDelCatalogo() {
        return catalogo.altura();
    }

    public Lista<Asignatura> asignaturasEnOrden() {
        return catalogo.enOrden();
    }

    public int numeroDeAsignaturas() {
        return porIndice.length;
    }

    public void agregarDependencia(int codigoPrevia, int codigoPosterior) {
        Asignatura previa = buscar(codigoPrevia);
        Asignatura posterior = buscar(codigoPosterior);
        assert previa != null : "No existe " + codigoPrevia;
        assert posterior != null : "No existe " + codigoPosterior;
        posterior.agregarRequisito(previa);
    }

    public int numeroDeDependencias() {
        int total = 0;
        for (int i = 0; i < porIndice.length; i++) {
            total = total + porIndice[i].numeroDeRequisitos();
        }
        return total;
    }

    public int creditosDelPlan() {
        int total = 0;
        for (int curso = 0; curso < CURSOS; curso++) {
            for (int semestre = 0; semestre < SEMESTRES; semestre++) {
                total = total + plan[curso][semestre].creditos();
            }
        }
        return total;
    }

    public void imprimirPlan() {
        System.out.println(nombre);
        for (int curso = 0; curso < CURSOS; curso++) {
            for (int semestre = 0; semestre < SEMESTRES; semestre++) {
                plan[curso][semestre].imprimir();
            }
        }
        System.out.println("  Total: " + creditosDelPlan() + " ECTS");
    }

    // ---------------------------------------------------------------- grafo

    public Lista<Asignatura> requisitosPendientes(Alumno alumno, Asignatura asignatura) {
        Lista<Asignatura> pendientes = new Lista<>();
        Recorrido<Asignatura> recorrido = asignatura.recorrerRequisitos();
        while (recorrido.haySiguiente()) {
            Asignatura previa = recorrido.siguiente();
            if (!alumno.haSuperado(previa)) {
                pendientes.insertarAlFinal(previa);
            }
        }
        return pendientes;
    }

    // DFS iterativo con una Pila. Se marca al apilar, como en el metro.
    // haciaDelante = true : lo que queda bloqueado si no se supera el origen
    // haciaDelante = false: todo lo que hay que superar antes del origen
    public Lista<Asignatura> alcanzables(Asignatura origen, boolean haciaDelante) {
        boolean[] visitada = new boolean[porIndice.length];
        Pila<Asignatura> pendientes = new Pila<>();

        visitada[origen.getIndice()] = true;
        pendientes.apilar(origen);
        while (!pendientes.estaVacia()) {
            Asignatura actual = pendientes.desapilar();
            Recorrido<Asignatura> vecinas = haciaDelante ? actual.recorrerHabilita() : actual.recorrerRequisitos();
            while (vecinas.haySiguiente()) {
                Asignatura vecina = vecinas.siguiente();
                if (!visitada[vecina.getIndice()]) {
                    visitada[vecina.getIndice()] = true;
                    pendientes.apilar(vecina);
                }
            }
        }

        Lista<Asignatura> resultado = new Lista<>();
        for (int i = 0; i < porIndice.length; i++) {
            if (visitada[i] && porIndice[i] != origen) {
                resultado.insertarAlFinal(porIndice[i]);
            }
        }
        return resultado;
    }

    // Orden topológico (algoritmo de Kahn) con una Cola.
    // oleada[i] = 1 si no tiene requisitos; si no, 1 + la oleada de su última
    // previa. La cola saca las asignaturas en oleadas no decrecientes, así que
    // la última previa en salir es la de oleada más alta.
    // oleada[i] = 0 significa que nunca quedó libre: está en un ciclo o depende de uno.
    private int[] calcularOleadas() {
        int[] pendientes = new int[porIndice.length];
        int[] oleada = new int[porIndice.length];
        Cola<Asignatura> libres = new Cola<>();

        for (int i = 0; i < porIndice.length; i++) {
            pendientes[i] = porIndice[i].numeroDeRequisitos();
            if (pendientes[i] == 0) {
                oleada[i] = 1;
                libres.encolar(porIndice[i]);
            }
        }
        while (!libres.estaVacia()) {
            Asignatura actual = libres.desencolar();
            Recorrido<Asignatura> siguientes = actual.recorrerHabilita();
            while (siguientes.haySiguiente()) {
                Asignatura siguiente = siguientes.siguiente();
                pendientes[siguiente.getIndice()]--;
                if (pendientes[siguiente.getIndice()] == 0) {
                    oleada[siguiente.getIndice()] = oleada[actual.getIndice()] + 1;
                    libres.encolar(siguiente);
                }
            }
        }
        return oleada;
    }

    public Lista<Asignatura> sinOrdenar() {
        int[] oleada = calcularOleadas();
        Lista<Asignatura> atrapadas = new Lista<>();
        for (int i = 0; i < porIndice.length; i++) {
            if (oleada[i] == 0) {
                atrapadas.insertarAlFinal(porIndice[i]);
            }
        }
        return atrapadas;
    }

    public boolean planSinCiclos() {
        return sinOrdenar().estaVacia();
    }

    // Holgura = semestre en el que el plan pone la asignatura - oleada mínima.
    // Holgura 0: no admite ni un retraso en la cadena de requisitos.
    public void imprimirOleadas() {
        int[] oleada = calcularOleadas();
        int maxima = 0;
        for (int i = 0; i < porIndice.length; i++) {
            if (oleada[i] > maxima) {
                maxima = oleada[i];
            }
        }
        for (int nivel = 1; nivel <= maxima; nivel++) {
            System.out.print("  Oleada " + nivel + ":");
            int enEstaOleada = 0;
            for (int i = 0; i < porIndice.length; i++) {
                if (oleada[i] == nivel) {
                    enEstaOleada++;
                    if (nivel > 1) {
                        System.out.print(" " + porIndice[i].getCodigo());
                    }
                }
            }
            if (nivel == 1) {
                System.out.print(" " + enEstaOleada + " asignaturas sin requisitos");
            }
            System.out.println();
        }
        System.out.println("  Sin holgura: el plan las pone en el primer semestre posible (oleada = semestre del plan):");
        for (int i = 0; i < porIndice.length; i++) {
            Asignatura asignatura = porIndice[i];
            if (oleada[i] > 1 && asignatura.getSemestreDelPlan() == oleada[i]) {
                System.out.println("    " + asignatura + ": semestre " + asignatura.getSemestreDelPlan() + " del plan, oleada " + oleada[i]);
            }
        }
    }

    // ------------------------------------------------------------ matrícula

    public String matricular(Alumno alumno, int codigo) {
        Asignatura asignatura = buscar(codigo);
        if (asignatura == null) {
            return alumno + ": RECHAZADA, no existe ninguna asignatura con código " + codigo;
        }
        if (alumno.estaEsperando(asignatura)) {
            return alumno + ": RECHAZADA " + asignatura + ", ya está en su lista de espera";
        }
        String motivo = motivoDeRechazo(alumno, asignatura);
        if (motivo != null) {
            return alumno + ": RECHAZADA " + asignatura + ", " + motivo;
        }
        if (asignatura.tieneCupo()) {
            Cupo cupo = asignatura.getCupo();
            if (!cupo.hayPlaza()) {
                if (cupo.renuncio(alumno)) {
                    return alumno + ": RECHAZADA " + asignatura + ", renunció a esta lista de espera y no puede volver a ella este curso";
                }
                int puesto = cupo.ponerEnEspera(alumno);
                alumno.esperar(asignatura);
                return alumno + ": EN ESPERA " + asignatura + ", grupo lleno (" + cupo.getPlazas() + " plazas), puesto " + puesto + " de la cola";
            }
            cupo.admitir(alumno);
        }
        alumno.matricular(asignatura);
        return alumno + ": MATRICULADA " + asignatura;
    }

    private String motivoDeRechazo(Alumno alumno, Asignatura asignatura) {
        if (alumno.haSuperado(asignatura)) {
            return "ya está superada";
        }
        if (alumno.estaMatriculado(asignatura)) {
            return "ya está matriculada";
        }
        Lista<Asignatura> faltan = requisitosPendientes(alumno, asignatura);
        if (!faltan.estaVacia()) {
            return "le falta superar " + enTexto(faltan);
        }
        if (asignatura.esOptativa() && alumno.tieneOptativaDelBloque(asignatura.getBloqueOptativo())) {
            return "ya tiene otra asignatura del bloque " + asignatura.getNombreBloque();
        }
        int creditos = alumno.creditosMatriculados() + asignatura.getCreditos();
        if (creditos > MAX_CREDITOS_MATRICULA) {
            return "se iría a " + creditos + " ECTS y el máximo es " + MAX_CREDITOS_MATRICULA;
        }
        return null;
    }

    public String anularMatricula(Alumno alumno, int codigo) {
        Asignatura asignatura = buscar(codigo);
        if (asignatura == null) {
            return alumno + ": NO ANULADA, no existe ninguna asignatura con código " + codigo;
        }
        if (!alumno.anular(asignatura)) {
            return alumno + ": NO ANULADA " + asignatura + ", no estaba matriculado";
        }
        String texto = alumno + ": ANULADA " + asignatura;
        if (asignatura.tieneCupo()) {
            asignatura.getCupo().liberar(alumno);
            texto = texto + admitirDesdeEspera(asignatura);
        }
        return texto;
    }

    // Se desencola hasta encontrar a alguien que siga esperando y siga cumpliendo
    // las reglas. Quien renunció se descarta al salir, como las copias sobrantes
    // en la pila del DFS.
    private String admitirDesdeEspera(Asignatura asignatura) {
        Cupo cupo = asignatura.getCupo();
        String texto = "";
        boolean admitido = false;
        while (!admitido && cupo.hayEspera()) {
            Alumno siguiente = cupo.siguienteEnEspera();
            if (cupo.renuncio(siguiente)) {
                texto = texto + "\n      sale de la cola " + siguiente + ": había renunciado, se descarta";
            } else {
                siguiente.dejarDeEsperar(asignatura);
                String motivo = motivoDeRechazo(siguiente, asignatura);
                if (motivo != null) {
                    texto = texto + "\n      sale de la cola " + siguiente + ": ya no cumple (" + motivo + "), se descarta";
                } else {
                    cupo.admitir(siguiente);
                    siguiente.matricular(asignatura);
                    texto = texto + "\n      sale de la cola " + siguiente + ": MATRICULADA";
                    admitido = true;
                }
            }
        }
        if (!admitido) {
            texto = texto + "\n      cola vacía: la plaza queda libre (" + cupo.getOcupadas() + "/" + cupo.getPlazas() + ")";
        }
        return texto;
    }

    public String renunciarAEspera(Alumno alumno, int codigo) {
        Asignatura asignatura = buscar(codigo);
        if (asignatura == null || !alumno.dejarDeEsperar(asignatura)) {
            return alumno + ": NADA QUE HACER, no estaba esperando " + codigo;
        }
        asignatura.getCupo().anotarRenuncia(alumno);
        return alumno + ": RENUNCIA a la espera de " + asignatura + " (su entrada sigue en la cola hasta que le toque salir)";
    }

    private String enTexto(Lista<Asignatura> asignaturas) {
        String texto = "";
        Recorrido<Asignatura> recorrido = asignaturas.recorrido();
        while (recorrido.haySiguiente()) {
            texto = texto + recorrido.siguiente();
            if (recorrido.haySiguiente()) {
                texto = texto + ", ";
            }
        }
        return texto;
    }
}
