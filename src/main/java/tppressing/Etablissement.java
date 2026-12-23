package tppressing;

/*GUERIN Pénélope, DESCOURS Roman
 * DA
 * Gestion d'un pressing 
 * 19 novembre 2026
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
/**
 * Gère le pressing : les clients, les dépôts et les tarifs.
 * Permet d'ajouter et de rechercher des clients,
 * d'enregistrer les dépôts et les retraits.
 */
public class Etablissement {

    private String nom;
    private int nbreClients;
    private int nbreDepots;
    private Client[] tabClients;
    private Depot[] tabDepots;
    private double[][] tabTarifs;
    private static final int MAX_CLIENTS = 50;
    private static final int MAX_DEPOTS = 25;
    private static final String FICH_CLIENTS = "fichierclients.txt";

    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
        this.nbreClients = 0;
        this.nbreDepots = 0;
    }

    public void afficher() {
        System.out.println("nom = " + nom);
        System.out.println("tarifs :");
        for (int i = 0; i < tabTarifs.length; i++) {
            for (int j = 0; j < tabTarifs[i].length; j++) {
                System.out.print(tabTarifs[i][j] + " € ");
            }
            System.out.println();
        }
        System.out.println("clients :");
        for (int i = 0; i < nbreClients; i++) {
            System.out.println(tabClients[i]);
        }
        System.out.println("dépôts :");
        for (int i = 0; i < nbreDepots; i++) {
            System.out.println(tabDepots[i]);
        }
    }

    public Client rechercher(String nom, String tel) {
        for (int i = 0; i < nbreClients; i++) {
            if (tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel)) {
                return tabClients[i];
            }
        }
        return null;
    }

    public Client ajouter(String nom, String tel) {
        return inserer(new Client(nom, tel));
    }

    public Client ajouter(String nom, String tel, String email) {
        return inserer(new Client(nom, tel, email));
    }

    private Client inserer(Client nouveau) {
        if (nbreClients == MAX_CLIENTS || rechercher(nouveau.getNom(), nouveau.getTel()) != null) {
            return null; // tableau plein ou client déjà existant
        }
        int i = nbreClients - 1;
        while (i >= 0 && tabClients[i].placerApres(nouveau)) {
            tabClients[i + 1] = tabClients[i]; // décale vers la droite
            i--;
        }
        tabClients[i + 1] = nouveau;
        nbreClients++;
        return nouveau;
    }

    public double ajouter(Client client, char categorie, boolean repassage) {
        return ajouterDepot(client, new PrestationExpress(categorie, repassage));
    }

    public double ajouter(Client client, char categorie) {
        return ajouterDepot(client, new PrestationStandard(categorie));
    }

    public double ajouter(Client client, char categorie, int typeTache) {
        return ajouterDepot(client, new PrestationIntensive(categorie, typeTache));
    }

    private double ajouterDepot(Client client, Prestation prest) {
        if (nbreDepots == MAX_DEPOTS) {
            return -1; // tableau plein
        }
        double prix = prest.nettoyage(tabTarifs);
        tabDepots[nbreDepots] = new Depot(nbreDepots + 1, client, prest, prix, LocalDateTime.now());
        nbreDepots++;
        return prix;
    }
    

    
    public void versFichierClients() throws IOException {
        FileWriter fw = new FileWriter(FICH_CLIENTS);
        for (int i = 0; i < nbreClients; i++) {
            String chaine = tabClients[i].versFichier();
            fw.write(chaine + System.lineSeparator());
        }

        fw.close();
    }

    public void depuisFichierClients() throws IOException {
        FileReader fr = new FileReader(FICH_CLIENTS);
        BufferedReader br = new BufferedReader(fr);
        String ligne = br.readLine();
        nbreClients = 0;
        while (ligne != null) {
            String[] infos = ligne.split("[ :]+");
            Client cl = null;
            if (infos.length == 3) {
                cl = new Client(infos[0], infos[1], infos[2]);
            } else {
                cl = new Client(infos[0], infos[1]);
            }
            tabClients[nbreClients] = cl;
            nbreClients++;
            ligne=br.readLine();
        }
        fr.close();
    }
}
