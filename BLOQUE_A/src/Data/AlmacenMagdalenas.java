package Data;
import beans.Magdalena;
public class AlmacenMagdalenas {
    private static final int SIZE = 5;
    private Magdalena[] lstMagdalenas = new Magdalena[SIZE];
    private int contMagdalenas = -1; // Reiniciar contador a -1

    public AlmacenMagdalenas() {}

    // Almacén lleno (Evitar overflow)
    public void addMagdalena(Magdalena miMagdalena) {
        if (contMagdalenas < SIZE - 1) { // Límite de posición 4 (SIZE-1)
            contMagdalenas++;
            this.lstMagdalenas[contMagdalenas] = miMagdalena;
        } else {
            System.out.println("NO CABEN MAS PUTAS MAGDALENAS"); // [cite: 19]
        }
    }

    // Contador del almacén
    public int getCantidad() {
        return contMagdalenas + 1; // Sumamos 1 porque el contador empieza en -1
    }

    //  Imprimir todo el almacén (Posición + Nombre)
    public void printAlmacen() {
        for (int i = 0; i <= contMagdalenas; i++) {
            System.out.println("Posición " + i + ": " + lstMagdalenas[i]);
        }
    }

    //¿Está vacío el almacén?
    public boolean estaVacio() {
        return contMagdalenas == -1;
    }

    // Primera magdalena
    public Magdalena getPrimera() {
        if (estaVacio()) return null;
        return lstMagdalenas[0];
    }

    // Última magdalena
    public Magdalena getUltima() {
        if (estaVacio()) return null;
        return lstMagdalenas[contMagdalenas];
    }

    // Vaciar almacén [cite: 27, 28]
    public void vaciarAlmacen() {
        this.lstMagdalenas = new Magdalena[SIZE];
        reiniciarContador(); // [cite: 32]
    }

    //  Método interno para reiniciar [cite: 29, 30]
    private void reiniciarContador() {
        this.contMagdalenas = -1; //
    }
}
