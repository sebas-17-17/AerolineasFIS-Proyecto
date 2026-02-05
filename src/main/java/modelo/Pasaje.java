
package modelo;

public class Pasaje {
     private String fila;
    private String columna;

    public Pasaje (String fila, String columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public String getCodigo() {
        return fila + columna;
    }

    @Override
    public String toString() {
        return "Fila: " + fila + " y columna: " + columna;
    }
    
}
