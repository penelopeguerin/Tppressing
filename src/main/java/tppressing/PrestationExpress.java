package tppressing;
/*GUERIN Pénélope, DESCOURS Roman
 * DA
 * Gestion d'un pressing 
 * 19 novembre 2026
 */
public class PrestationExpress extends Prestation {
    private boolean repassage;
    
    
    public PrestationExpress (char categorie, boolean repassage) {
        super(categorie);
        this.repassage = repassage ;
    }
    public double nettoyage(double[][] tabTarifs) {
        double prix = super.nettoyage(tabTarifs);
        if (repassage) {
            prix = prix + tabTarifs[3][indiceCategorie()];
        }
        return prix;
    }
    public String toString() {
        return super.toString() + ", repassage = " + repassage;
    }
}

