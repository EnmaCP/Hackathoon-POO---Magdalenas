package beans;

public class Magdalena {

    // 1º atributos
    private int id;
    private String nombre;
    private float precio;
    private boolean hasChocolate;
    // 2º constructor/es
     // Tipos de constructores:
            // A) Constructor vacío: tiene el MISMO nombre que la clase, son PUBLICOS, no puede haber más de un constructor con el mismo nombre y parámetros
    public Magdalena(){

    }
    public Magdalena(String nombre){
        this.nombre = nombre;
        // cuando pondo "this" hace referencia a las variables que hay arriba.
        // Aquí guardo en la variable nombre (de aquí, de este archivo) que guarde el nombre. Pero recuerda que es privada
    }

    // Para recuperar el nombre
    public String getNombre(){
        return this.nombre;
    }

    // Para imprimir el nombre
    public void printNombre(){
        System.out.println(this.nombre);
    }

    // 3º Métodos (funciones/procedimientos)
        // 3.1 getter/setters
    // fin
}
