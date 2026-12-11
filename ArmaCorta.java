/** Arma corta (ej. pistola o revólver). */
public class ArmaCorta extends Arma {

    private boolean esAutomatica;

    public ArmaCorta(String marca, double calibre, int capacidadMuniciones,
                     int alcanceMetros, EstadoArma estado, boolean esAutomatica) {
        super(marca, calibre, capacidadMuniciones, alcanceMetros, estado);
        this.esAutomatica = esAutomatica;
    }

    /** true si el alcance es mayor a 200 metros. */
    public boolean puedeDispararAMasDe200m() {
        return getAlcanceMetros() > 200;
    }

    public boolean isEsAutomatica() { return esAutomatica; }
    public void setEsAutomatica(boolean esAutomatica) { this.esAutomatica = esAutomatica; }

    @Override
    public String toString() {
        return super.toString() + " {automática=" + esAutomatica + "}";
    }
}
