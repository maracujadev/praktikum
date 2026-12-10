public class GeometrischeObjekteMain {

    public static void main(String[] args) {
        GeometrischeObjekte sammlung = new GeometrischeObjekte();

        erstelleQuader(sammlung, 3, 4, 5);
        erstelleQuader(sammlung, 16, -1, 15);
        erstelleQuader(sammlung, 200, 200, 200);

        erstelleWuerfel(sammlung, -207.15);
        erstelleWuerfel(sammlung, 4);
        erstelleWuerfel(sammlung, 200);

        sammlung.ausgeben();
    }

    private static void erstelleQuader(GeometrischeObjekte sammlung, double laenge, double breite, double hoehe) {
        try {
            Quader quader = new Quader(laenge, breite, hoehe);
            sammlung.add(quader);
        } catch (GeometrischesObjektException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
    }

    private static void erstelleWuerfel(GeometrischeObjekte sammlung, double seitenlaenge) {
        try {
            Wuerfel wuerfel = new Wuerfel(seitenlaenge);
            sammlung.add(wuerfel);
        } catch (GeometrischesObjektException e) {
            System.out.println("Fehler: " + e.getMessage());
        }
    }
}
