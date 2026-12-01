public class Arbol {
    private static class Nodo {
        String nombre; Lista<Nodo> hijos = new Lista<>();
        Nodo(String nombre) { this.nombre=nombre; }
    }
    private final Nodo raiz = new Nodo("Menú principal");
    public void agregar(String categoria, Canal canal) {
        Nodo grupo = null;
        for (int i=0; i<raiz.hijos.tamano(); i++) {
            Nodo n=raiz.hijos.obtener(i); if (n.nombre.equals(categoria)) grupo=n;
        }
        if (grupo==null) { grupo=new Nodo(categoria); raiz.hijos.agregar(grupo); }
        grupo.hijos.agregar(new Nodo(canal.getCodigo()+" - "+canal.getNombre()));
    }
    public void mostrar() {
        System.out.println(raiz.nombre);
        for(int i=0;i<raiz.hijos.tamano();i++) {
            Nodo grupo=raiz.hijos.obtener(i); System.out.println("  "+grupo.nombre);
            for(int j=0;j<grupo.hijos.tamano();j++) System.out.println("    "+grupo.hijos.obtener(j).nombre);
        }
    }
}