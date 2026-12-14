public class Ejemplo {

    private static final String[] PRIMER_CURSO = {"IYA001", "IYA003", "IYA058", "IYA009", "IYA011",
        "IYA010", "IYA005", "CSJ145", "IYA007", "IYA008"};
    private static final String[] SEGUNDO_CURSO = {"IYA022", "CSJ038", "IYA023", "IYA025", "IYA028",
        "IYA027", "IYA004", "IYA024", "IYA026", "IDI002"};

    private static Grado grado;

    public static void main(String[] args) {
        grado = PlanUneatlantico.crear();
        mostrarGrado();
        mostrarGrafo();
        simularLucia();
        simularMarcos();
        simularCarla();
        simularSergio();
        simularPablo();
    }


    private static void mostrarGrado() {
        titular("1. EL GRADO: lista de cursos > lista de semestres > lista de asignaturas (> opciones)");
        System.out.print(grado.pintar(null));
        System.out.println("Nodos Asignatura (4 huecos optativos y sus 20 opciones incluidos): " + grado.contarAsignaturas());
        System.out.println("Créditos del grado (cada hueco optativo cuenta una vez): " + grado.calcularCreditos());
        Lista<Curso> cursos = grado.getCursos();
        for (int posicionCurso = 0; posicionCurso < cursos.contarElementos(); posicionCurso++) {
            Curso curso = cursos.getElemento(posicionCurso);
            Lista<Semestre> semestres = curso.getSemestres();
            System.out.print("  " + curso + ": " + curso.calcularCreditos() + " ECTS =");
            for (int posicionSemestre = 0; posicionSemestre < semestres.contarElementos(); posicionSemestre++) {
                System.out.print(" " + semestres.getElemento(posicionSemestre).calcularCreditos());
            }
            System.out.println();
        }
    }

    private static void mostrarGrafo() {
        titular("2. LOS REQUISITOS (grafo dirigido, " + grado.contarRequisitos() + " aristas)");
        Asignatura programacionUno = grado.buscarAsignatura("IYA003");
        Asignatura programacionDos = grado.buscarAsignatura("IYA005");
        Asignatura inteligenciaArtificial = grado.buscarAsignatura("IYA051");

        System.out.println("¿Por qué Programación I tiene que ver con Inteligencia Artificial?");
        Lista<Requisito> cadena = grado.buscarCadena(programacionUno, inteligenciaArtificial);
        for (int posicion = 0; posicion < cadena.contarElementos(); posicion++) {
            Requisito requisito = cadena.getElemento(posicion);
            System.out.println("  " + requisito.getPrevia() + " --" + requisito.describirTipo() + "--> " + requisito.getPosterior());
        }
        System.out.println("¿Y Física con Inteligencia Artificial? "
                + (grado.buscarCadena(grado.buscarAsignatura("IYA011"), inteligenciaArtificial).estaVacia() ? "Ninguna cadena." : "Hay cadena."));

        System.out.println("Si suspendes Programación II, quedan BLOQUEADAS (solo aristas obligatorias):");
        imprimirAsignaturas(grado.buscarAfectadas(programacionDos, true));
        System.out.println("Y en riesgo (contando también las recomendadas):");
        imprimirAsignaturas(grado.buscarAfectadas(programacionDos, false));
    }


    private static void simularLucia() {
        Alumno lucia = new Alumno("Lucía", grado);
        Expediente expediente = lucia.getExpediente();
        titular("3. LUCÍA: reconocimientos de FP, límite de créditos, optativas y TFG");

        expediente.reconocer(grado.buscarAsignatura("IYA001"), "CFGS Administración de Sistemas");
        expediente.reconocer(grado.buscarAsignatura("CSJ145"), "CFGS Administración de Sistemas");
        expediente.reconocer(grado.buscarAsignatura("IYA003"), "CFGS Administración de Sistemas");

        Matricula primera = expediente.abrirMatricula("2026-27");
        matricularVarias(expediente, primera, PRIMER_CURSO);
        matricularVarias(expediente, primera, new String[]{"TFGII"});
        calificarTodas(expediente, 7.5);
        expediente.comprobarPermanenciaPrimerCurso();

        Matricula segunda = expediente.abrirMatricula("2027-28");
        matricularVarias(expediente, segunda, SEGUNDO_CURSO);
        matricularVarias(expediente, segunda, new String[]{"IYA038", "IDI003", "IYA040", "IYA041", "IYA042", "IYA039"});
        calificarTodas(expediente, 8.0);

        Matricula tercera = expediente.abrirMatricula("2028-29");
        matricularVarias(expediente, tercera, new String[]{"IYA041", "IDI003", "OPT1", "CSJ003", "CSJ076",
            "IYA039", "IYA042", "IYA043", "CSJ007", "IYA040"});
        matricularVarias(expediente, tercera, new String[]{"IDI004"});
        calificarTodas(expediente, 8.5);
        System.out.print(expediente.sacarAvisosNuevos());

        Matricula cuarta = expediente.abrirMatricula("2029-30");
        matricularVarias(expediente, cuarta, new String[]{"IDI004", "PRII01", "IYA049", "IYA051",
            "CSJ146", "IYA063", "TFGII", "IYA050", "CSJ118", "IYA064"});
        expediente.calificar(grado.buscarAsignatura("TFGII"), Intento.ORDINARIA, 9.5);
        calificarTodas(expediente, 9.0);
        expediente.calificar(grado.buscarAsignatura("TFGII"), Intento.ORDINARIA, 9.5);
        System.out.print(expediente.sacarAvisosNuevos());

        System.out.println("\nExpediente de " + lucia.getNombre() + ":");
        System.out.print(expediente.describir());
        System.out.println("¿Titulada? " + (expediente.estaTitulado() ? "Sí" : "No"));
    }


    private static void simularMarcos() {
        Alumno marcos = new Alumno("Marcos", grado);
        Expediente expediente = marcos.getExpediente();
        titular("4. MARCOS: suspensos, extraordinaria, cola de pendientes y bloqueo en cascada");

        Matricula primera = expediente.abrirMatricula("2026-27");
        matricularVarias(expediente, primera, PRIMER_CURSO);
        calificar(expediente, "IYA011", Intento.ORDINARIA, Intento.NO_PRESENTADO);
        calificar(expediente, "IYA011", Intento.EXTRAORDINARIA, 5.5);
        calificar(expediente, "IYA005", Intento.ORDINARIA, 3.2);
        calificar(expediente, "IYA005", Intento.EXTRAORDINARIA, 4.1);
        calificar(expediente, "IYA010", Intento.ORDINARIA, 2.0);
        calificar(expediente, "IYA010", Intento.EXTRAORDINARIA, 4.4);
        calificar(expediente, "IYA003", Intento.EXTRAORDINARIA, 6.0);
        calificarTodas(expediente, 6.0);
        expediente.comprobarPermanenciaPrimerCurso();
        System.out.print(expediente.sacarAvisosNuevos());
        System.out.println("Pendientes al acabar 2026-27: " + expediente.describirPendientes());

        Matricula segunda = expediente.abrirMatricula("2027-28");
        matricularVarias(expediente, segunda, SEGUNDO_CURSO);
        calificar(expediente, "IYA005", Intento.ORDINARIA, 6.0);
        calificar(expediente, "IYA010", Intento.ORDINARIA, Intento.NO_PRESENTADO);
        calificar(expediente, "IYA010", Intento.EXTRAORDINARIA, Intento.NO_PRESENTADO);
        calificarTodas(expediente, 5.0);
        System.out.print(expediente.sacarAvisosNuevos());

        System.out.println("\nEl grado de Marcos (✔ aprobada · ✘ suspensa/NP · ◐ matriculada · ≈ reconocida · ⛔ agotada · · sin cursar):");
        imprimirSoloCursos(expediente, 2);
        System.out.println("Expediente:");
        System.out.print(expediente.describir());
    }


    private static void simularCarla() {
        Alumno carla = new Alumno("Carla", grado);
        Expediente expediente = carla.getExpediente();
        titular("5. CARLA: suspende una optativa y se cambia a otra del mismo hueco");

        Matricula primera = expediente.abrirMatricula("2028-29");
        matricularVarias(expediente, primera, new String[]{"CSJ003"});
        calificar(expediente, "CSJ003", Intento.ORDINARIA, 3.0);
        calificar(expediente, "CSJ003", Intento.EXTRAORDINARIA, 3.5);

        Matricula segunda = expediente.abrirMatricula("2029-30");
        matricularVarias(expediente, segunda, new String[]{"IYA061"});
        expediente.anular(segunda, grado.buscarAsignatura("CSJ003"));
        matricularVarias(expediente, segunda, new String[]{"IYA061"});
        calificar(expediente, "IYA061", Intento.ORDINARIA, 7.0);
        expediente.anular(segunda, grado.buscarAsignatura("IYA061"));
        System.out.print(expediente.sacarAvisosNuevos());
        System.out.print(expediente.describir());
    }


    private static void simularSergio() {
        Alumno sergio = new Alumno("Sergio", grado);
        Expediente expediente = sergio.getExpediente();
        titular("6. SERGIO: seis suspensos de Estadística y fuera por permanencia");

        Matricula primera = expediente.abrirMatricula("2026-27");
        matricularVarias(expediente, primera, new String[]{"CSJ038"});
        String[] cursosAcademicos = {"2026-27", "2027-28", "2028-29"};
        for (int posicion = 0; posicion < cursosAcademicos.length; posicion++) {
            if (posicion > 0) {
                expediente.abrirMatricula(cursosAcademicos[posicion]);
            }
            calificar(expediente, "CSJ038", Intento.ORDINARIA, 3.0 + posicion * 0.5);
            calificar(expediente, "CSJ038", Intento.EXTRAORDINARIA, 3.5 + posicion * 0.5);
        }
        Matricula cuarta = expediente.abrirMatricula("2029-30");
        matricularVarias(expediente, cuarta, new String[]{"CSJ038"});
        System.out.print(expediente.sacarAvisosNuevos());
        System.out.print(expediente.describir());
    }


    private static void simularPablo() {
        Alumno pablo = new Alumno("Pablo", grado);
        Expediente expediente = pablo.getExpediente();
        titular("7. PABLO: primer año flojo, incumple la permanencia");

        Matricula primera = expediente.abrirMatricula("2026-27");
        matricularVarias(expediente, primera, PRIMER_CURSO);
        calificar(expediente, "IYA011", Intento.ORDINARIA, 5.0);
        Lista<Asignatura> asignaturas = primera.getAsignaturas();
        for (int posicion = 0; posicion < asignaturas.contarElementos(); posicion++) {
            Asignatura asignatura = asignaturas.getElemento(posicion);
            if (expediente.estaPorCalificar(asignatura)) {
                expediente.calificar(asignatura, Intento.ORDINARIA, Intento.NO_PRESENTADO);
                expediente.calificar(asignatura, Intento.EXTRAORDINARIA, 2.5);
            }
        }
        expediente.comprobarPermanenciaPrimerCurso();
        System.out.print(expediente.sacarAvisosNuevos());
        System.out.println("Créditos superados: " + expediente.contarCreditosSuperados());
    }


    private static void matricularVarias(Expediente expediente, Matricula matricula, String[] codigos) {
        for (int posicion = 0; posicion < codigos.length; posicion++) {
            expediente.matricular(matricula, grado.buscarAsignatura(codigos[posicion]));
        }
    }

    private static void calificar(Expediente expediente, String codigo, String convocatoria, double nota) {
        expediente.calificar(grado.buscarAsignatura(codigo), convocatoria, nota);
    }

    private static void calificarTodas(Expediente expediente, double nota) {
        Lista<Asignatura> asignaturas = expediente.getMatriculaActual().getAsignaturas();
        for (int posicion = 0; posicion < asignaturas.contarElementos(); posicion++) {
            Asignatura asignatura = asignaturas.getElemento(posicion);
            if (expediente.estaPorCalificar(asignatura)) {
                expediente.calificar(asignatura, Intento.ORDINARIA, nota);
            }
        }
    }

    private static void imprimirSoloCursos(Expediente expediente, int hastaCurso) {
        String[] lineas = grado.pintar(expediente).split("\n");
        int cursoActual = 0;
        for (int posicion = 0; posicion < lineas.length; posicion++) {
            if (lineas[posicion].startsWith("    Curso ")) {
                cursoActual++;
            }
            if (cursoActual <= hastaCurso) {
                System.out.println(lineas[posicion]);
            }
        }
    }

    private static void imprimirAsignaturas(Lista<Asignatura> asignaturas) {
        for (int posicion = 0; posicion < asignaturas.contarElementos(); posicion++) {
            System.out.println("  - " + asignaturas.getElemento(posicion));
        }
    }

    private static void titular(String texto) {
        System.out.println("\n" + "=".repeat(78) + "\n" + texto + "\n" + "=".repeat(78));
    }
}
