package tppressing;
/*GUERIN Pénélope, DESCOURS Roman
 * DA
 * Gestion d'un pressing 
 * 19 novembre 2026
 */
public class Client {
    private String nom ;
    private String tel ; 
    private String email ;
    
    public Client (String nom, String tel) {
        this.nom = nom ;
        this.tel = tel ;
        this.email=null;
    }
    
    public Client (String nom, String tel, String email) {
        this(nom, tel) ;
        this.email = email ;
    }
    
    public String toString() {
        return("nom : " + nom + ", numéro de tel : " + tel + ", email :" + email) ;
    }
    
    public boolean placerApres(Client autre) {
        int comparaison = this.nom.compareTo(autre.nom);
        if (comparaison == 0) {
            comparaison = this.tel.compareTo(autre.tel);
        }
    return comparaison > 0;
    }
    
    public String getNom() {
        return nom;
    }

    public String getTel() {
        return tel;
    }
    
   public String versFichier() {
        String ligne = this.nom + " : " + this.tel;
        if (this.email!=null){ 
           ligne = ligne + " : " + this.email;
        } 
        return ligne;
   }
}
