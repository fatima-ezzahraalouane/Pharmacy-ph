import java.time.LocalDate;
import java.util.Date;

abstract public class Medicament {

    private String nom;
    private double prix;
    private int quantiteStock;
    private LocalDate dateExpiration;

    public Medicament(String nom, double prix, int quantiteStock, LocalDate dateExpiration) {
        this.nom = nom;
        this.prix = prix;
        this.quantiteStock = quantiteStock;
        this.dateExpiration = dateExpiration;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getQuantiteStock() {
        return quantiteStock;
    }

    public void setQuantiteStock(int quantiteStock) {
        this.quantiteStock = quantiteStock;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public abstract double calculerPrixFinal();

    public abstract String getTypeMedicament();

    public boolean estPerime(){
        return false;
    }


    @Override
    public String toString() {
        return "Nom: " + nom +
                ", Prix: " + prix +
                ", Quantité en stock: " + quantiteStock +
                ", Date d'expiration: " + dateExpiration;
    }
}
