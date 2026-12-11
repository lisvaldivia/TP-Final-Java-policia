import java.util.ArrayList;

/** Escuadrón policial: agrupa policías y las armas que posee. */
public class Escuadron {

    private String nombre;
    private String comisaria;
    private ArrayList<Policia> policias;
    private ArrayList<Arma> armas;

    public Escuadron(String nombre, String comisaria) {
        this.nombre = nombre;
        this.comisaria = comisaria;
        this.policias = new ArrayList<>();
        this.armas = new ArrayList<>();
    }

    /**
     * Incorpora un policía y actualiza ambos lados de la relación.
     * Se rechaza si el policía ya pertenece a un escuadrón.
     */
    public void agregarPolicia(Policia p) {
        if (p == null) {
            throw new IllegalArgumentException("El policía no puede ser null.");
        }
        if (p.getEscuadron() != null) {
            throw new IllegalStateException("El policía " + p.getApellido()
                    + " ya pertenece a un escuadrón.");
        }
        policias.add(p);
        p.setEscuadron(this);
    }

    /** Incorpora un arma al escuadrón (se ignora si ya estaba cargada). */
    public void agregarArma(Arma a) {
        if (a == null) {
            throw new IllegalArgumentException("El arma no puede ser null.");
        }
        if (!armas.contains(a)) {
            armas.add(a);
        }
    }

    public int cantidadIntegrantes() {
        return policias.size();
    }

    /** Muestra por consola cada arma y su policía (o "Sin asignar"). */
    public void listarArmas() {
        System.out.println("Armas del escuadrón " + nombre + ":");
        for (Arma a : armas) {
            System.out.println(" - " + a);
        }
    }

    public int cantidadArmasEnCondiciones() {
        int cantidad = 0;
        for (Arma a : armas) {
            if (a.estaEnCondiciones()) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getComisaria() { return comisaria; }
    public void setComisaria(String comisaria) { this.comisaria = comisaria; }

    public ArrayList<Policia> getPolicias() { return policias; }
    public ArrayList<Arma> getArmas() { return armas; }

    @Override
    public String toString() {
        return "Escuadrón " + nombre + " - Comisaría " + comisaria;
    }
}
