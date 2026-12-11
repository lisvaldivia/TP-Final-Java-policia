/** Prueba de todas las funcionalidades del sistema. */
public class Main {

    public static void main(String[] args) {

        // 1) Un escuadrón con 4 policías
        Escuadron escuadron = new Escuadron("Alfa", "1ra de Tres de Febrero");
        Policia p1 = new Policia("Juan", "Pérez", 1001);
        Policia p2 = new Policia("María", "Gómez", 1002);
        Policia p3 = new Policia("Carlos", "López", 1003);
        Policia p4 = new Policia("Lucía", "Fernández", 1004);
        escuadron.agregarPolicia(p1);
        escuadron.agregarPolicia(p2);
        escuadron.agregarPolicia(p3);
        escuadron.agregarPolicia(p4);

        // 2) 2 armas cortas y 2 largas, con distintos estados y calibres
        ArmaCorta corta1 = new ArmaCorta("Taurus", 9, 15, 250, EstadoArma.EN_USO, true);
        ArmaCorta corta2 = new ArmaCorta("Bersa", 7.65, 8, 50, EstadoArma.EN_USO, false);
        ArmaLarga larga1 = new ArmaLarga("Remington", 12, 6, 80, EstadoArma.NUEVA,
                true, "Intervenciones tácticas", 3);
        ArmaLarga larga2 = new ArmaLarga("FAL", 7.62, 20, 600, EstadoArma.EN_USO,
                true, "Operativos de alto riesgo", 5);

        // 3) Asignación (larga2 queda sin asignar) y alta en el escuadrón
        p1.asignarArma(corta1);
        p2.asignarArma(corta2);
        p3.asignarArma(larga1);
        // p4 queda sin arma y larga2 queda sin policía

        escuadron.agregarArma(corta1);
        escuadron.agregarArma(corta2);
        escuadron.agregarArma(larga1);
        escuadron.agregarArma(larga2);

        // 4) Salidas por consola
        System.out.println(escuadron);
        System.out.println("\nCantidad de integrantes: " + escuadron.cantidadIntegrantes());

        System.out.println();
        escuadron.listarArmas();

        System.out.println("\nArmas en condiciones de ser usadas: "
                + escuadron.cantidadArmasEnCondiciones());

        System.out.println("\n¿Las armas cortas disparan a más de 200 m?");
        System.out.println(" - " + corta1.getMarca() + " (" + corta1.getAlcanceMetros() + " m): "
                + corta1.puedeDispararAMasDe200m());
        System.out.println(" - " + corta2.getMarca() + " (" + corta2.getAlcanceMetros() + " m): "
                + corta2.puedeDispararAMasDe200m());

        System.out.println("\nComparación de armas largas:");
        int cmp = larga1.compareTo(larga2);
        System.out.println(" - " + larga1.getMarca() + " (nivel " + larga1.getNivel() + ") vs "
                + larga2.getMarca() + " (nivel " + larga2.getNivel() + ") -> compareTo = " + cmp);
        if (cmp > 0) {
            System.out.println("   " + larga1.getMarca() + " es mayor.");
        } else if (cmp < 0) {
            System.out.println("   " + larga2.getMarca() + " es mayor.");
        } else {
            System.out.println("   Tienen el mismo nivel.");
        }

        // 5) Casos de error
        System.out.println("\n--- Casos de error ---");

        try {
            new ArmaLarga("Mossberg", 12, 5, 70, EstadoArma.NUEVA, false, "Prueba", 7);
        } catch (IllegalArgumentException e) {
            System.out.println("Arma larga con nivel 7 rechazada: " + e.getMessage());
        }

        try {
            p1.asignarArma(larga2); // p1 ya tiene arma
        } catch (IllegalStateException e) {
            System.out.println("Policía con arma rechazado: " + e.getMessage());
        }

        try {
            p4.asignarArma(corta1); // corta1 ya tiene policía
        } catch (IllegalStateException e) {
            System.out.println("Arma ya asignada rechazada: " + e.getMessage());
        }
    }
}
