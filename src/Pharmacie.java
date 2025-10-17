import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;

public class Pharmacie {

    private ArrayList<Medicament> inventaire;
    private HashMap<String, Integer> ventesJour;

    public void ajouterMedicament(Medicament m) {
        inventaire.add(m);
    }

    public void vendreMedicament(String nom, int quantite) {
        for (Medicament m : inventaire) {

            if (m.getNom().equals(nom)) {
                 if (m.getQuantiteStock() >= quantite) {
                    m.setQuantiteStock(m.getQuantiteStock() - quantite);
                }
            }
        }
    }

    public ArrayList<Medicament> getMedicamentsExpires() {
        ArrayList<Medicament> expires = new ArrayList<>();
        for (Medicament m : inventaire) {
            if (m.estPerime()) {
                expires.add(m);
            }
        }
        return expires;
    }

    public void afficherInventaire() {

        for (Medicament m : inventaire) {

            System.out.println(m);
        }
    }

}






