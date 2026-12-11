/**
 * Representa a un policía. Pertenece a un escuadrón y tiene (como máximo) una única arma.
 * El escuadrón y el arma se completan mediante los métodos de relación.
 */
public class Policia {

    private String nombre;
    private String apellido;
    private int legajo;
    private Escuadron escuadron;
    private Arma arma;

    public Policia(String nombre, String apellido, int legajo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.legajo = legajo;
    }

    /**
     * Asigna un arma a este policía actualizando AMBOS lados de la relación.
     *
     * Decisión de diseño: la asignación se RECHAZA (IllegalStateException) si
     *  - el policía ya tiene un arma, o
     *  - el arma ya está asignada a otro policía.
     * Así se respetan las reglas "una única arma por policía" y "un arma, un único policía".
     * Para reasignar habría que desasignar primero de forma explícita.
     */
    public void asignarArma(Arma arma) {
        if (arma == null) {
            throw new IllegalArgumentException("El arma no puede ser null.");
        }
        if (this.arma != null) {
            throw new IllegalStateException("El policía " + apellido + " (legajo " + legajo
                    + ") ya tiene un arma asignada.");
        }
        if (arma.getPolicia() != null) {
            throw new IllegalStateException("El arma " + arma.getMarca()
                    + " ya está asignada a otro policía.");
        }
        this.arma = arma;
        arma.setPolicia(this);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public int getLegajo() { return legajo; }
    public void setLegajo(int legajo) { this.legajo = legajo; }

    public Escuadron getEscuadron() { return escuadron; }
    public void setEscuadron(Escuadron escuadron) { this.escuadron = escuadron; }

    public Arma getArma() { return arma; }

    /** Solo nombre, apellido y legajo: no imprime el arma para evitar recursión infinita. */
    @Override
    public String toString() {
        return nombre + " " + apellido + " (legajo " + legajo + ")";
    }
}
