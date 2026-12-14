public class Main {

    public static void main(String[] args) {
        Carrera carrera = CatalogoUneatlantico.crearPlan();
        crearRepeticiones(carrera);

        Expediente expediente = new Expediente(carrera);
        expediente.establecerSemestreActual(3);

        Pantalla pantalla = new Pantalla(carrera, expediente);
        Recorridos recorridos = new Recorridos(carrera);
        OrdenTopologico orden = new OrdenTopologico(carrera);
        Planificador planificador = new Planificador(carrera, expediente);

        Pantalla.titulo("Mi plan de estudios");
        pantalla.imprimirPlan();

        Pantalla.titulo("Mis repeticiones");
        pantalla.imprimirRepeticiones();

        Pantalla.titulo("Mi progreso");
        expediente.imprimirProgreso();

        Pantalla.titulo("Datos del grafo");
        pantalla.imprimirResumen();

        Pantalla.titulo("Conexiones de algunas asignaturas");
        pantalla.imprimirConexiones("LOG");
        pantalla.imprimirConexiones("DISC");
        pantalla.imprimirConexiones("EDA1");
        pantalla.imprimirConexiones("IGPS");

        Pantalla.titulo("Rutas");
        recorridos.imprimirRuta("PRG1", "IA");
        recorridos.imprimirRuta("LOG", "TFG");
        recorridos.imprimirRuta("PRG1", "BD2");

        Pantalla.titulo("Qué hay antes y qué hay después");
        recorridos.imprimirTodoLoPrevio("IA");
        recorridos.imprimirTodoLoPrevio("TFG");
        recorridos.imprimirTodoLoQueDepende("EDA1");
        recorridos.imprimirTodoLoQueDepende("LOG");

        Pantalla.titulo("Comprobaciones");
        planificador.comprobarCalendario();
        orden.imprimirOrdenParaCursar();
        orden.imprimirCadenaMasLarga();

        Pantalla.titulo("Próxima matrícula");
        planificador.imprimirSiguienteMatricula();

        Pantalla.titulo("¿Y si suspendo...?");
        planificador.imprimirImpactoDeSuspender("EDA1");
        planificador.imprimirImpactoDeSuspender("BD1");
        planificador.imprimirImpactoDeSuspender("REDES");
    }

    private static void crearRepeticiones(Carrera carrera) {
        carrera.repetir("IGPS");
        carrera.repetir("MAT2");
        carrera.repetir("DISC");
        carrera.repetir("LOG");
    }
}