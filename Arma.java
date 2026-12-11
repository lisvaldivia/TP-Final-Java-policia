/**
 * Clase abstracta que agrupa las características comunes de todas las armas.
 * No tiene sentido instanciar un arma que no sea corta ni larga.
 */
public abstract class Arma {

    private String marca;
    private double calibre;            // en milímetros
    private int capacidadMuniciones;
    private int alcanceMetros;
    private EstadoArma estado;
    private Policia policia;           // null = sin asignar

    public Arma(String marca, double calibre, int capacidadMuniciones,
                int alcanceMetros, EstadoArma estado) {
        this.marca = marca;
        this.calibre = calibre;
        this.capacidadMuniciones = capacidadMuniciones;
        this.alcanceMetros = alcanceMetros;
        this.estado = estado;
    }

    /** true solo si el arma está EN_USO y su calibre es >= 9 mm. Vale para cualquier tipo de arma. */
    public boolean estaEnCondiciones() {
        return estado == EstadoArma.EN_USO && calibre >= 9;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public double getCalibre() { return calibre; }
    public void setCalibre(double calibre) { this.calibre = calibre; }

    public int getCapacidadMuniciones() { return capacidadMuniciones; }
    public void setCapacidadMuniciones(int capacidadMuniciones) { this.capacidadMuniciones = capacidadMuniciones; }

    public int getAlcanceMetros() { return alcanceMetros; }
    public void setAlcanceMetros(int alcanceMetros) { this.alcanceMetros = alcanceMetros; }

    public EstadoArma getEstado() { return estado; }
    public void setEstado(EstadoArma estado) { this.estado = estado; }

    public Policia getPolicia() { return policia; }

    /**
     * Uso interno de la relación: la asignación debe hacerse con Policia.asignarArma(...)
     * para que ambos lados queden consistentes.
     */
    void setPolicia(Policia policia) { this.policia = policia; }

    /**
     * Del policía se muestran únicamente nombre, apellido y legajo (o "Sin asignar").
     * Se arma el texto a mano, sin depender del toString() del policía, para evitar recursión.
     */
    @Override
    public String toString() {
        String textoPolicia = (policia == null)
                ? "Sin asignar"
                : policia.getNombre() + " " + policia.getApellido() + " (legajo " + policia.getLegajo() + ")";
        return getClass().getSimpleName() + " [marca=" + marca
                + ", calibre=" + calibre + " mm"
                + ", municiones=" + capacidadMuniciones
                + ", alcance=" + alcanceMetros + " m"
                + ", estado=" + estado
                + ", policía=" + textoPolicia + "]";
    }
}
