
package tppressing;

/*GUERIN Pénélope, DESCOURS Roman
 * DA
 * Gestion d'un pressing 
 * 19 novembre 2026
 */
public class PrestationStandard extends Prestation {

    public PrestationStandard(char categorie) {
        super(categorie);

    }

    public double detachage(double[][] tabTarifs) {
        return tabTarifs[2][indiceCategorie()];
    }

    public double nettoyage(double[][] tabTarifs) {
        return super.nettoyage(tabTarifs) + detachage(tabTarifs) + tabTarifs[3][indiceCategorie()];
    }

    public String toString() {
        return super.toString();
    }
}
