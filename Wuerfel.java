public class Wuerfel implements GeometrischesObjekt {
  private double seitenlaenge;

  public Wuerfel(double seitenlaenge) throws GeometrischesObjektException {
                                                                            
    if (seitenlaenge < 0) {
      String nachricht = "Wuerfel: Parameter seitenlaenge < 0; Wert: " + seitenlaenge;
      throw new GeometrischesObjektException(nachricht);

    }
    this.seitenlaenge = seitenlaenge;
  }

  public double getSeitenlaenge() {
    return seitenlaenge;
  }

  public double getVolumen() {
    return Math.pow(seitenlaenge, 3);
  }

  public double getOberflaeche() {
    return 6 * Math.pow(seitenlaenge, 2);
  }

  public String toString() {
    return "Würfel mit\nSeitenlänge = " + getSeitenlaenge()
        + "\nVolumen = " + getVolumen()
        + "\nOberfläche = " + getOberflaeche();
  }
}
