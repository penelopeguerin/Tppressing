package tppressing;

import java.io.IOException;

/*GUERIN Pénélope, DESCOURS Roman
 * DA
 * Gestion d'un pressing 
 * 19 novembre 2026
 */
public class TPPressing {

    public static void main(String[] args) throws IOException {
        double[][] tarifs = {
            {8, 12, 14},
            {4, 4.20, 4.40},
            {3, 4.50, 5.25},
            {5, 5, 8}};
        Etablissement pressing = new Etablissement("Pressing epf", tarifs);
        pressing.depuisFichierClients();
        pressing.afficher();

        /*
        pressing.ajouter("Martin", "0688884444");
        pressing.ajouter("Dupont", "0633333333");
        pressing.ajouter("Francois", "0688888888", "francois.pasqua@epf.fr");*/
        Client c = pressing.rechercher("Dupont", "0633333333");

        System.out.println(pressing.ajouter(c, 'A', true));  // express A avec repassage : 17.0
        System.out.println(pressing.ajouter(c, 'B'));        // standard B : 25.7
        System.out.println(pressing.ajouter(c, 'A', 1));     // intensive A, tache de sueur : 21.1·
        pressing.afficher();
        pressing.versFichierClients();
    }
}
