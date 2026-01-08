package data;

import beans.Magdalena;

public class AlmacenMagdalenas {
    static final int SIZE = 10;
    private Magdalena[] lista = new Magdalena[SIZE];

    // Eliminar por posición
    public boolean eliminarPorPosicion(int pos) {
        if (pos >= 0 && pos < SIZE && lista[pos] != null) {
            lista[pos] = null;
            return true;
        }
        return false;
    }

    // Eliminar por nombre (solo la primera que encuentre)
    public boolean eliminarPorNombre(String nombre) {
        for (int i = 0; i < SIZE; i++) {
            if (lista[i] != null && lista[i].getNombre().equalsIgnoreCase(nombre)) {
                lista[i] = null;
                return true; // Sale en cuanto borra la primera
            }
        }
        return false;
    }

    // Eliminar todas las repetidas (Devuelve cuántas elimina)
    public int eliminarTodas(String nombre) {
        int contador = 0;
        for (int i = 0; i < SIZE; i++) {
            if (lista[i] != null && lista[i].getNombre().equalsIgnoreCase(nombre)) {
                lista[i] = null;
                contador++;
            }
        }
        return contador;
    }

    // Compactar almacén (recoloca nulls al final)
    public void compactar() {
        Magdalena[] aux = new Magdalena[SIZE];
        int j = 0;
        for (int i = 0; i < SIZE; i++) {
            if (lista[i] != null) {
                aux[j] = lista[i];
                j++;
            }
        }
        lista = aux;
    }

    // Insertar en posición (desplazando a la derecha)
    public boolean insertarEn(int pos, Magdalena m) {
        if (pos < 0 || pos >= SIZE || lista[SIZE - 1] != null) return false;

        // Movemos los elementos para hacer hueco
        for (int i = SIZE - 1; i > pos; i--) {
            lista[i] = lista[i - 1];
        }
        lista[pos] = m;
        return true;
    }

    // Intercambiar posiciones
    public void intercambiar(int p1, int p2) {
        if (p1 >= 0 && p1 < SIZE && p2 >= 0 && p2 < SIZE) {
            Magdalena temp = lista[p1];
            lista[p1] = lista[p2];
            lista[p2] = temp;
        }
    }

    // Ordenar alfabéticamente (Método Burbuja)
    public void ordenarPorNombre() {
        for (int i = 0; i < SIZE - 1; i++) {
            for (int j = 0; j < SIZE - 1 - i; j++) {
                // Comparamos si el nombre actual es "mayor" que el siguiente
                if (lista[j] != null && lista[j+1] != null) {
                    if (lista[j].getNombre().compareToIgnoreCase(lista[j+1].getNombre()) > 0) {
                        intercambiar(j, j + 1);
                    }
                }
            }
        }
    }

    // Informe del almacén
    public void printInforme() {
        System.out.println("--- ESTADO DEL ALMACÉN ---");
        for (int i = 0; i < SIZE; i++) {
            String contenido = (lista[i] != null) ? lista[i].getNombre() : "[Vacío]";
            System.out.println("Posición " + i + ": " + contenido);
        }
    }

    // Resumen corto
    public String resumen() {
        int total = 0;
        // Lógica simplificada: cuenta cuántos no son null
        for (Magdalena m : lista) {
            if (m != null) total++;
        }
        return "Total: " + total;
    }

    // Clonar almacén completo
    public AlmacenMagdalenas clonar() {
        AlmacenMagdalenas nuevo = new AlmacenMagdalenas();
        for (int i = 0; i < SIZE; i++) {
            nuevo.lista[i] = this.lista[i];
        }
        return nuevo;
    }
}