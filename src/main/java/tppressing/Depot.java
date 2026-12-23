
package tppressing;

/*GUERIN Pénélope, DESCOURS Roman
 * DA
 * Gestion d'un pressing 
 * 19 novembre 2026
 */

import java.time.LocalDateTime;

/**
 * Représente un dépôt fait par un client au pressing,
 * depuis son enregistrement jusqu'à son retrait.
 */
public class Depot {
    private int num; 
    private Client client;
    private Prestation prest; 
    private double prix; 
    private LocalDateTime dateD;
    private LocalDateTime dateR; 
   
    public Depot ( int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {
   
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix; 
        this.dateD = dateD; 
      
    }
    

    public String toString() {
        String res = "num = " + num + ", client = " + client + ", prestation = " + prest
               + ", prix = " + prix + " €, dateD = " + dateD;
        if (dateR != null) {
            res = res + ", dateR = " + dateR;
        }
    return res;
    }
    
    public void retirer() {
       dateR = LocalDateTime.now();
    }
    
    public Client getClient() {
        return client;
    }
    
    public LocalDateTime getDateR() {
        return dateR; 
    }
}

