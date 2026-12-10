import java.util.List;
import java.util.ArrayList;

public class GeometrischeObjekte {
  private List<GeometrischesObjekt> objekte;

  public GeometrischeObjekte() {
    objekte = new ArrayList<GeometrischesObjekt>();
  }

  public void add(GeometrischesObjekt objekt) {
    objekte.add(objekt);
  }

  public int getAnzahl() {
    return objekte.size();
  }

  public double berechneGesamtesVolumen() {
    double summe = 0;
    for (GeometrischesObjekt objekt : objekte) {
      summe = summe + objekt.getVolumen();
    }
    return summe;
  }

  public double berechneGesamteOberflaeche() {
    double summe = 0;
    for (GeometrischesObjekt objekt : objekte) {
      summe = summe + objekt.getOberflaeche();
    }
    return summe;
  }

  public void ausgeben() {
    System.out.println("Anzahl: " + getAnzahl());
    for (GeometrischesObjekt objekt : objekte) {
      System.out.println(objekt.toString());
    }
    System.out.println("Gesamtes Volumen: " + berechneGesamtesVolumen());
    System.out.println("Gesamte Oberfläche: " + berechneGesamteOberflaeche());
  }
  
}
