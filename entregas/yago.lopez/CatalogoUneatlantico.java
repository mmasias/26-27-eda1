public class CatalogoUneatlantico {

    public static Carrera crearPlan() {
        Carrera carrera = new Carrera("Grado en Ingeniería Informática · UNEATLANTICO (Santander)");
        crearAsignaturas(carrera);
        crearConexiones(carrera);
        return carrera;
    }

    private static void crearAsignaturas(Carrera c) {
        c.añadirAsignatura("TEO", "Tecnología y Estructura de Ordenadores", 1, 6, "BA");
        c.añadirAsignatura("PRG1", "Programación I", 1, 6, "BA");
        c.añadirAsignatura("IGPS", "Introducción a la Gestión de Proyectos de Software", 1, 6, "OB");
        c.añadirAsignatura("MAT1", "Matemática I", 1, 6, "BA");
        c.añadirAsignatura("FIS", "Física", 1, 6, "BA");

        c.añadirAsignatura("MAT2", "Matemática II", 2, 6, "BA");
        c.añadirAsignatura("PRG2", "Programación II", 2, 6, "BA");
        c.añadirAsignatura("TIC", "Tecnologías de la Información y Comunicación", 2, 6, "OB");
        c.añadirAsignatura("DISC", "Matemática Discreta", 2, 6, "BA");
        c.añadirAsignatura("LOG", "Lógica", 2, 6, "BA");

        c.añadirAsignatura("REDES", "Redes de Ordenadores", 3, 6, "OB");
        c.añadirAsignatura("EST", "Estadística", 3, 6, "BA");
        c.añadirAsignatura("BD1", "Bases de Datos I", 3, 6, "OB");
        c.añadirAsignatura("EDA1", "Estructuras de Datos y Algoritmos I", 3, 6, "OB");
        c.añadirAsignatura("NUM", "Matemática Numérica", 3, 6, "BA");

        c.añadirAsignatura("LP", "Lenguajes de Programación", 4, 6, "OB");
        c.añadirAsignatura("SO", "Sistemas Operativos", 4, 6, "OB");
        c.añadirAsignatura("BD2", "Bases de Datos II", 4, 6, "OB");
        c.añadirAsignatura("EDA2", "Estructuras de Datos y Algoritmos II", 4, 6, "OB");
        c.añadirAsignatura("ING2", "Inglés II", 4, 6, "OB");

        c.añadirAsignatura("IS1", "Ingeniería de Software I", 5, 6, "OB");
        c.añadirAsignatura("SDPP", "Sistemas Distribuidos y Programación en Paralelo", 5, 6, "OB");
        c.añadirAsignatura("ETI", "Ética y Legislación Informática", 5, 6, "OB");
        c.añadirAsignatura("ING3", "Inglés III", 5, 6, "OB");
        c.añadirOptativa("ORG", "Organización de Empresas", 5, "Optativa I");
        c.añadirOptativa("INVM", "Investigación de Mercados", 5, "Optativa I");
        c.añadirOptativa("TPCV", "Teoría y Práctica de la Comunicación Visual", 5, "Optativa I");
        c.añadirOptativa("CONT1", "Contabilidad I", 5, "Optativa I");
        c.añadirOptativa("LAB1", "Laboratorio de Nuevas Tendencias en Tecnologías I", 5, "Optativa I");

        c.añadirAsignatura("IS2", "Ingeniería de Software II", 6, 6, "OB");
        c.añadirAsignatura("DSI", "Dirección de Sistemas de Información", 6, 6, "OB");
        c.añadirAsignatura("SEG", "Seguridad Informática y Criptografía", 6, 6, "OB");
        c.añadirAsignatura("ING4", "Inglés IV", 6, 6, "OB");
        c.añadirOptativa("RRHH", "Recursos Humanos", 6, "Optativa II");
        c.añadirOptativa("MKE", "Marketing Estratégico y Operativo", 6, "Optativa II");
        c.añadirOptativa("SIC", "Sociedad de la Información y el Conocimiento", 6, "Optativa II");
        c.añadirOptativa("CONT2", "Contabilidad II", 6, "Optativa II");
        c.añadirOptativa("LAB2", "Laboratorio de Nuevas Tendencias en Tecnologías II", 6, "Optativa II");

        c.añadirAsignatura("PRACT", "Practicum", 7, 6, "PR");
        c.añadirAsignatura("PW1", "Programación Web I", 7, 6, "OB");
        c.añadirAsignatura("IA", "Inteligencia Artificial", 7, 6, "OB");
        c.añadirAsignatura("PROY", "Proyectos", 7, 6, "OB");
        c.añadirOptativa("AUT", "Automática y Control", 7, "Optativa III");
        c.añadirOptativa("MKD", "Marketing Digital y Medios Interactivos", 7, "Optativa III");
        c.añadirOptativa("ANI", "Animación Digital", 7, "Optativa III");
        c.añadirOptativa("MFIN", "Matemáticas Financieras", 7, "Optativa III");
        c.añadirOptativa("TGPS1", "Taller de Gestión de Proyectos de Software I", 7, "Optativa III");

        c.añadirAsignatura("TFG", "Trabajo de Fin de Grado", 8, 12, "TFG");
        c.añadirAsignatura("PW2", "Programación Web II", 8, 6, "OB");
        c.añadirAsignatura("ECO", "Economía de la Empresa y Emprendedores", 8, 6, "OB");
        c.añadirOptativa("APL", "Administración de la Producción y Logística", 8, "Optativa IV");
        c.añadirOptativa("CCI", "Comunicación Corporativa e Institucional", 8, "Optativa IV");
        c.añadirOptativa("CPM", "Creación de Productos Multimedia", 8, "Optativa IV");
        c.añadirOptativa("AEF", "Análisis de Estados Financieros", 8, "Optativa IV");
        c.añadirOptativa("TGPS2", "Taller de Gestión de Proyectos de Software II", 8, "Optativa IV");
    }

    private static void crearConexiones(Carrera c) {
        c.conectar("PRG1", "PRG2");
        c.conectar("PRG2", "EDA1");
        c.conectar("DISC", "EDA1");
        c.conectar("EDA1", "EDA2");
        c.conectar("PRG2", "LP");
        c.conectar("EDA1", "LP");
        c.conectar("LP", "PW1");
        c.conectar("BD2", "PW1");
        c.conectar("PW1", "PW2");

        c.conectar("MAT1", "MAT2");
        c.conectar("MAT1", "EST");
        c.conectar("MAT2", "NUM");

        c.conectar("LOG", "BD1");
        c.conectar("BD1", "BD2");

        c.conectar("TEO", "REDES");
        c.conectar("TIC", "REDES");
        c.conectar("TEO", "SO");
        c.conectar("PRG2", "SO");
        c.conectar("SO", "SDPP");
        c.conectar("REDES", "SDPP");
        c.conectar("EDA2", "SDPP");
        c.conectar("REDES", "SEG");
        c.conectar("DISC", "SEG");
        c.conectar("SO", "SEG");

        c.conectar("IGPS", "IS1");
        c.conectar("PRG2", "IS1");
        c.conectar("BD2", "IS1");
        c.conectar("IS1", "IS2");
        c.conectar("IS1", "DSI");
        c.conectar("IS2", "PROY");
        c.conectar("DSI", "PROY");

        c.conectar("EDA2", "IA");
        c.conectar("EST", "IA");
        c.conectar("LOG", "IA");

        c.conectar("ING2", "ING3");
        c.conectar("ING3", "ING4");

        c.conectar("CONT1", "CONT2");
        c.conectar("CONT2", "AEF");
        c.conectar("LAB1", "LAB2");
        c.conectar("TGPS1", "TGPS2");
        c.conectar("MAT1", "MFIN");

        c.conectar("PROY", "TFG");
        c.conectar("IS2", "TFG");
    }
}