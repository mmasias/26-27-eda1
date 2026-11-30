
public class MiArray {

    public static void main(String[] args) {

        Array miArray = new Array(5);

        miArray.añadir(10);
        miArray.añadir(20);
        miArray.añadir(30);

        System.out.println("Array original:");
        miArray.imprimirArray();

        miArray.añadir(99, 1);

        System.out.println("Tras modificar la posicion 1:");
        miArray.imprimirArray();

        miArray.añadir(40);

        System.out.println("Tras añadir un elemento:");
        miArray.imprimirArray();

        System.out.println("Valor en posicion 2: "
                + miArray.obtenerValor(2));

        System.out.println("Numero de datos: "
                + miArray.getNumeroDatos());

        System.out.println("Capacidad disponible: "
                + miArray.obtenerCapacidadDisponible());
    }
}
