
package tppressing;

/*GUERIN Pénélope, DESCOURS Roman
 * DA
 * Gestion d'un pressing 
 * 19 novembre 2026
 */
/**
 * Représente une prestation proposée par le pressing.
 */
public class Prestation {
    private char categorie ;
    
    public Prestation (char categorie) {
        this.categorie = categorie ;
    }
    protected int indiceCategorie() {
        return categorie - 'A'; // 'A' -> 0, 'B' -> 1, 'C' -> 2
    }

    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][indiceCategorie()];
    }

    public double sechage(double[][] tabTarifs) {
        return tabTarifs[1][indiceCategorie()];
    }

    public double detachage(double[][] tabTarifs) {
        return 0; 
    }

    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs);
    }
    public String toString() {
        return("catégorie = " + categorie) ;
    }
}
