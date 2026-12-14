public class DatosUneatlantico {
    public static final int PLAZAS_POR_OPTATIVA = 25; // supuesto
    public static final int PLAZAS_LABORATORIO = 2; // supuesto, pequeño a propósito

    public static Grado crearGrado() {
        Asignatura[] asignaturas = {
            // 1º curso, semestre 1
            new Asignatura(1110, "Tecnología y Estructura de Ordenadores", 6),
            new Asignatura(1120, "Programación I", 6),
            new Asignatura(1130, "Introducción a la Gestión de Proyectos de Software", 6),
            new Asignatura(1140, "Matemática I", 6),
            new Asignatura(1150, "Física", 6),
            // 1º curso, semestre 2
            new Asignatura(1210, "Matemática II", 6),
            new Asignatura(1220, "Programación II", 6),
            new Asignatura(1230, "Tecnologías de la Información y Comunicación", 6),
            new Asignatura(1240, "Matemática Discreta", 6),
            new Asignatura(1250, "Lógica", 6),
            // 2º curso, semestre 1
            new Asignatura(2110, "Redes de Ordenadores", 6),
            new Asignatura(2120, "Estadística", 6),
            new Asignatura(2130, "Bases de Datos I", 6),
            new Asignatura(2140, "Estructuras de Datos y Algoritmos I", 6),
            new Asignatura(2150, "Matemática Numérica", 6),
            // 2º curso, semestre 2
            new Asignatura(2210, "Lenguajes de Programación", 6),
            new Asignatura(2220, "Sistemas Operativos", 6),
            new Asignatura(2230, "Bases de Datos II", 6),
            new Asignatura(2240, "Estructuras de Datos y Algoritmos II", 6),
            new Asignatura(2250, "Inglés II", 6),
            // 3º curso, semestre 1
            new Asignatura(3110, "Ingeniería de Software I", 6),
            new Asignatura(3120, "Sistemas Distribuidos y Programación en Paralelo", 6),
            new Asignatura(3130, "Ética y Legislación Informática", 6),
            new Asignatura(3140, "Inglés III", 6),
            new Asignatura(3151, "Organización de Empresas", 6),
            new Asignatura(3152, "Investigación de Mercados", 6),
            new Asignatura(3153, "Teoría y Práctica de la Comunicación Visual", 6),
            new Asignatura(3154, "Contabilidad I", 6),
            new Asignatura(3155, "Laboratorio de Nuevas Tendencias en Tecnologías I", 6),
            // 3º curso, semestre 2
            new Asignatura(3210, "Ingeniería de Software II", 6),
            new Asignatura(3220, "Dirección de Sistemas de Información", 6),
            new Asignatura(3230, "Seguridad Informática y Criptografía", 6),
            new Asignatura(3240, "Inglés IV", 6),
            new Asignatura(3251, "Recursos Humanos", 6),
            new Asignatura(3252, "Marketing Estratégico y Operativo", 6),
            new Asignatura(3253, "Sociedad de la Información y el Conocimiento", 6),
            new Asignatura(3254, "Contabilidad II", 6),
            new Asignatura(3255, "Laboratorio de Nuevas Tendencias en Tecnologías II", 6),
            // 4º curso, semestre 1
            new Asignatura(4110, "Practicum", 6),
            new Asignatura(4120, "Programación Web I", 6),
            new Asignatura(4130, "Inteligencia Artificial", 6),
            new Asignatura(4140, "Proyectos", 6),
            new Asignatura(4151, "Automática y Control", 6),
            new Asignatura(4152, "Marketing Digital y Medios Interactivos", 6),
            new Asignatura(4153, "Animación Digital", 6),
            new Asignatura(4154, "Matemáticas Financieras", 6),
            new Asignatura(4155, "Taller de Gestión de Proyectos de Software I", 6),
            // 4º curso, semestre 2
            new Asignatura(4210, "Trabajo de Fin de Grado", 12),
            new Asignatura(4220, "Programación Web II", 6),
            new Asignatura(4230, "Economía de la Empresa y Emprendedores", 6),
            new Asignatura(4241, "Administración de la Producción y Logística", 6),
            new Asignatura(4242, "Comunicación Corporativa e Institucional", 6),
            new Asignatura(4243, "Creación de Productos Multimedia", 6),
            new Asignatura(4244, "Análisis de Estados Financieros", 6),
            new Asignatura(4245, "Taller de Gestión de Proyectos de Software II", 6),
        };

        Grado grado = new Grado("Grado en Ingeniería Informática (UNEATLÁNTICO)", asignaturas);

        // Dependencias: previa -> posterior ("posterior se apoya en previa").
        // Programación: la cadena que se ve en los propios repos de la asignatura
        grado.agregarDependencia(1120, 1220); // PRG2 empieza repasando PRG1
        grado.agregarDependencia(1220, 2140); // EDA1 empieza repasando PRG1 y PRG2
        grado.agregarDependencia(2140, 2240);
        grado.agregarDependencia(1220, 2210);
        grado.agregarDependencia(1220, 3110);
        // Matemáticas
        grado.agregarDependencia(1140, 1210);
        grado.agregarDependencia(1210, 2150);
        grado.agregarDependencia(1140, 2120);
        // Sistemas y redes
        grado.agregarDependencia(1110, 2110);
        grado.agregarDependencia(1110, 2220);
        grado.agregarDependencia(2110, 3120);
        grado.agregarDependencia(2220, 3120);
        // Datos y web
        grado.agregarDependencia(2130, 2230);
        grado.agregarDependencia(2130, 4120);
        grado.agregarDependencia(4120, 4220);
        // Ingeniería del software y proyectos
        grado.agregarDependencia(3110, 3210);
        grado.agregarDependencia(1130, 4140);
        grado.agregarDependencia(4140, 4210);
        grado.agregarDependencia(3210, 4210);
        // Otras
        grado.agregarDependencia(1240, 3230);
        grado.agregarDependencia(1240, 4130);
        grado.agregarDependencia(2240, 4130);
        grado.agregarDependencia(2250, 3140);
        grado.agregarDependencia(3140, 3240);
        // Optativas en dos partes
        grado.agregarDependencia(3154, 3254);
        grado.agregarDependencia(3155, 3255);
        grado.agregarDependencia(4155, 4245);

        // Cupos: todas las optativas tienen plazas limitadas. El laboratorio,
        // muy pocas, para que la lista de espera se vea con pocos alumnos.
        for (int i = 0; i < asignaturas.length; i++) {
            if (asignaturas[i].getCodigo() == 3155) {
                asignaturas[i].limitarPlazas(PLAZAS_LABORATORIO);
            } else if (asignaturas[i].esOptativa()) {
                asignaturas[i].limitarPlazas(PLAZAS_POR_OPTATIVA);
            }
        }
        return grado;
    }
}
