/** Arma larga (ej. fusil o escopeta). Se compara con otras armas largas por su nivel. */
public class ArmaLarga extends Arma implements Comparable<ArmaLarga> {

    private boolean tieneSelloRenar;
    private String descripcionUso;   // justifica su uso
    private int nivel;               // de 1 a 5

    /** @throws IllegalArgumentException si el nivel no está entre 1 y 5 */
    public ArmaLarga(String marca, double calibre, int capacidadMuniciones,
                     int alcanceMetros, EstadoArma estado,
                     boolean tieneSelloRenar, String descripcionUso, int nivel) {
        super(marca, calibre, capacidadMuniciones, alcanceMetros, estado);
        validarNivel(nivel);
        this.tieneSelloRenar = tieneSelloRenar;
        this.descripcionUso = descripcionUso;
        this.nivel = nivel;
    }

    private static void validarNivel(int nivel) {
        if (nivel < 1 || nivel > 5) {
            throw new IllegalArgumentException("El nivel debe estar entre 1 y 5 (recibido: " + nivel + ").");
        }
    }

    /** Un arma larga es mayor que otra si tiene mayor nivel. */
    @Override
    public int compareTo(ArmaLarga otra) {
        return Integer.compare(this.nivel, otra.nivel);
    }

    public boolean isTieneSelloRenar() { return tieneSelloRenar; }
    public void setTieneSelloRenar(boolean tieneSelloRenar) { this.tieneSelloRenar = tieneSelloRenar; }

    public String getDescripcionUso() { return descripcionUso; }
    public void setDescripcionUso(String descripcionUso) { this.descripcionUso = descripcionUso; }

    public int getNivel() { return nivel; }

    /** El setter también valida el rango para no permitir niveles inválidos después de construir. */
    public void setNivel(int nivel) {
        validarNivel(nivel);
        this.nivel = nivel;
    }

    @Override
    public String toString() {
        return super.toString() + " {sello RENAR=" + tieneSelloRenar
                + ", nivel=" + nivel + ", uso=" + descripcionUso + "}";
    }
}
