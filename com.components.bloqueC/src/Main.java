import beans.Magdalena;
import data.AlmacenMagdalenas;

public class Main {
    public static void main(String[] args) {
        AlmacenMagdalenas miAlmacen = new AlmacenMagdalenas();

        // Creamos unas cuantas
        miAlmacen.insertarEn(0, new Magdalena("Pistacho"));
        miAlmacen.insertarEn(1, new Magdalena("Chocolate"));
        miAlmacen.insertarEn(2, new Magdalena("Vainilla"));

        System.out.println("Antes de ordenar:");
        miAlmacen.printInforme();

        miAlmacen.ordenarPorNombre();

        System.out.println("\nDespués de ordenar:");
        miAlmacen.printInforme();
    }
}
