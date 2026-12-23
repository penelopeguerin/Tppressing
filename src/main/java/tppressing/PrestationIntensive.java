package tppressing;
/*GUERIN Pénélope, DESCOURS Roman
 * DA
 * Gestion d'un pressing 
 * 19 novembre 2026
 */
public class PrestationIntensive extends PrestationStandard {

    private int typeTache;
    private static final double[] MAJORATIONS = {0.10, 0.20, 0.30, 0.40};

    public PrestationIntensive(char categorie, int typeTache) {
        super(categorie);
        this.typeTache = typeTache;
    }

    public double lavage(double[][] tabTarifs) {
        return super.lavage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1]);
    }

    public double detachage(double[][] tabTarifs) {
        return super.detachage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1]);
    }

    public String toString() {
        return super.toString() + ", typeTache = " + typeTache;
    }
}
