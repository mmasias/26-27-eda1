public class PlanUneatlantico {

    private static final boolean OBLIGATORIO = true;
    private static final boolean RECOMENDADO = false;

    public static Grado crear() {
        Grado grado = new Grado("Grado en Ingeniería Informática");
        construirNodos(grado);
        construirRequisitos(grado);
        return grado;
    }

    private static void construirNodos(Grado grado) {
        Curso curso;
        Semestre semestre;
        Asignatura hueco;
        curso = grado.agregarCurso(1);
        semestre = curso.agregarSemestre(1);
        grado.agregarAsignatura(semestre, "IYA001", "Tecnología y Estructura de Ordenadores", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA003", "Programación I", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA058", "Introducción a la Gestión de Proyectos de Software", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA009", "Matemática I", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA011", "Física", 6, Asignatura.OBLIGATORIA);
        semestre = curso.agregarSemestre(2);
        grado.agregarAsignatura(semestre, "IYA010", "Matemática II", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA005", "Programación II", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "CSJ145", "Tecnologías de la Información y Comunicación", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA007", "Matemática Discreta", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA008", "Lógica", 6, Asignatura.OBLIGATORIA);

        curso = grado.agregarCurso(2);
        semestre = curso.agregarSemestre(1);
        grado.agregarAsignatura(semestre, "IYA022", "Redes de Ordenadores", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "CSJ038", "Estadística", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA023", "Bases de Datos I", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA025", "Estructuras de Datos y Algoritmos I", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA028", "Matemática Numérica", 6, Asignatura.OBLIGATORIA);
        semestre = curso.agregarSemestre(2);
        grado.agregarAsignatura(semestre, "IYA027", "Lenguajes de Programación", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA004", "Sistemas Operativos", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA024", "Bases de Datos II", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA026", "Estructuras de Datos y Algoritmos II", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IDI002", "Inglés II", 6, Asignatura.IDIOMA);

        curso = grado.agregarCurso(3);
        semestre = curso.agregarSemestre(1);
        grado.agregarAsignatura(semestre, "IYA038", "Ingeniería de Software I", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA040", "Sistemas Distribuidos y Programación en Paralelo", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA041", "Ética y Legislación Informática", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IDI003", "Inglés III", 6, Asignatura.IDIOMA);
        hueco = grado.agregarHuecoOptativo(semestre, "OPT1", "Optativa I", 6);
        grado.agregarOpcion(hueco, "CSJ076", "Organización de Empresas");
        grado.agregarOpcion(hueco, "CSJ102", "Investigación de Mercados");
        grado.agregarOpcion(hueco, "CSJ011", "Teoría y Práctica de la Comunicación Visual");
        grado.agregarOpcion(hueco, "CSJ003", "Contabilidad I");
        grado.agregarOpcion(hueco, "IYA061", "Laboratorio de Nuevas Tendencias en Tecnologías I");
        semestre = curso.agregarSemestre(2);
        grado.agregarAsignatura(semestre, "IYA039", "Ingeniería de Software II", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA042", "Dirección de Sistemas de Información", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA043", "Seguridad Informática y Criptografía", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IDI004", "Inglés IV", 6, Asignatura.IDIOMA);
        hueco = grado.agregarHuecoOptativo(semestre, "OPT2", "Optativa II", 6);
        grado.agregarOpcion(hueco, "CSJ079", "Recursos Humanos");
        grado.agregarOpcion(hueco, "CSJ104", "Marketing Estratégico y Operativo");
        grado.agregarOpcion(hueco, "CSJ095", "Sociedad de la Información y el Conocimiento");
        grado.agregarOpcion(hueco, "CSJ007", "Contabilidad II");
        grado.agregarOpcion(hueco, "IYA062", "Laboratorio de Nuevas Tendencias en Tecnologías II");

        curso = grado.agregarCurso(4);
        semestre = curso.agregarSemestre(1);
        grado.agregarAsignatura(semestre, "PRII01", "Practicum", 6, Asignatura.PRACTICUM);
        grado.agregarAsignatura(semestre, "IYA049", "Programación Web I", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "IYA051", "Inteligencia Artificial", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "CSJ146", "Proyectos", 6, Asignatura.OBLIGATORIA);
        hueco = grado.agregarHuecoOptativo(semestre, "OPT3", "Optativa III", 6);
        grado.agregarOpcion(hueco, "IYA053", "Automática y Control");
        grado.agregarOpcion(hueco, "CSJ137", "Marketing Digital y Medios Interactivos");
        grado.agregarOpcion(hueco, "CSJ125", "Animación Digital");
        grado.agregarOpcion(hueco, "CSJ040", "Matemáticas Financieras");
        grado.agregarOpcion(hueco, "IYA063", "Taller de Gestión de Proyectos de Software I");
        semestre = curso.agregarSemestre(2);
        grado.agregarAsignatura(semestre, "TFGII", "Trabajo de Fin de Grado", 12, Asignatura.TFG);
        grado.agregarAsignatura(semestre, "IYA050", "Programación Web II", 6, Asignatura.OBLIGATORIA);
        grado.agregarAsignatura(semestre, "CSJ118", "Economía de la Empresa y Emprendedores", 6, Asignatura.OBLIGATORIA);
        hueco = grado.agregarHuecoOptativo(semestre, "OPT4", "Optativa IV", 6);
        grado.agregarOpcion(hueco, "CSJ041", "Administración de la Producción y Logística");
        grado.agregarOpcion(hueco, "CSJ063", "Comunicación Corporativa e Institucional");
        grado.agregarOpcion(hueco, "CSJ161", "Creación de Productos Multimedia");
        grado.agregarOpcion(hueco, "CSJ043", "Análisis de Estados Financieros");
        grado.agregarOpcion(hueco, "IYA064", "Taller de Gestión de Proyectos de Software II");
    }
    private static void construirRequisitos(Grado grado) {
        grado.agregarRequisito("IYA003", "IYA005", RECOMENDADO);
        grado.agregarRequisito("IYA005", "IYA025", OBLIGATORIO);
        grado.agregarRequisito("IYA005", "IYA027", OBLIGATORIO);
        grado.agregarRequisito("IYA025", "IYA026", RECOMENDADO);
        grado.agregarRequisito("IYA026", "IYA051", OBLIGATORIO);
        grado.agregarRequisito("IYA008", "IYA051", RECOMENDADO);
        grado.agregarRequisito("IYA009", "IYA010", RECOMENDADO);
        grado.agregarRequisito("IYA009", "IYA028", OBLIGATORIO);
        grado.agregarRequisito("IYA010", "IYA028", OBLIGATORIO);
        grado.agregarRequisito("IYA009", "CSJ038", RECOMENDADO);
        grado.agregarRequisito("IYA023", "IYA024", RECOMENDADO);
        grado.agregarRequisito("IYA024", "IYA049", RECOMENDADO);
        grado.agregarRequisito("IYA049", "IYA050", RECOMENDADO);
        grado.agregarRequisito("IYA001", "IYA004", RECOMENDADO);
        grado.agregarRequisito("IYA004", "IYA040", OBLIGATORIO);
        grado.agregarRequisito("IYA022", "IYA040", OBLIGATORIO);
        grado.agregarRequisito("IYA022", "IYA043", RECOMENDADO);
        grado.agregarRequisito("IYA007", "IYA043", RECOMENDADO);
        grado.agregarRequisito("IDI002", "IDI003", OBLIGATORIO);
        grado.agregarRequisito("IDI003", "IDI004", OBLIGATORIO);
        grado.agregarRequisito("IYA058", "IYA038", OBLIGATORIO);
        grado.agregarRequisito("IYA038", "IYA039", RECOMENDADO);
        grado.agregarRequisito("IYA038", "CSJ146", OBLIGATORIO);
        grado.agregarRequisito("CSJ003", "CSJ007", RECOMENDADO);
        grado.agregarRequisito("IYA061", "IYA062", RECOMENDADO);
        grado.agregarRequisito("IYA063", "IYA064", RECOMENDADO);
    }
}
