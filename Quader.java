public class Quader implements GeometrischesObjekt {
  private double laenge, breite, hoehe;

  public Quader(double laenge, double breite, double hoehe) throws GeometrischesObjektException {
    if (laenge < 0) {
      throw new GeometrischesObjektException("Quader: Parameter laenge < 0; Wert: " + laenge);
    }
    if (breite < 0) {
      throw new GeometrischesObjektException("Quader: Parameter breite < 0; Wert: " + breite);
    }
    if (hoehe < 0) {
      throw new GeometrischesObjektException("Quader: Parameter hoehe < 0; Wert: " + hoehe);
    }
    this.laenge = laenge;
    this.breite = breite;
    this.hoehe = hoehe;
  }

  public double getLaenge() {
    return laenge;
  }

  public double getBreite() {
    return breite;
  }

  public double getHoehe() {
    return hoehe;
  }

  public double getVolumen() {
    return laenge * breite * hoehe;
  }

  public double getOberflaeche() {
    return 2 * (laenge * breite + breite * hoehe + laenge * hoehe);
  }

  public String toString() {
    return "Quader mit\nLänge = " + getLaenge()
        + "\nBreite = " + getBreite()
        + "\nHöhe = " + getHoehe()
        + "\nVolumen = " + getVolumen()
        + "\nOberfläche = " + getOberflaeche();
  }
}
