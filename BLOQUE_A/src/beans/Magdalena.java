package beans;

public class Magdalena {
    private int id_magdalena;
    private String nombre;
    private double precio;
    private boolean hasChocolate;

    public String getNombre(String nombre){
        return this.nombre;
    }
    public void printNombre(String nombre){
        this.nombre= nombre;
        System.out.println("El nombre de la magdalena es:"+ nombre);
    }
}
