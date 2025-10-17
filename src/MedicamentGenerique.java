import java.time.LocalDate;
import java.util.Date;

public class MedicamentGenerique extends Medicament {
    public MedicamentGenerique(String nom, double prix, int quantiteStock, LocalDate dateExpiration) {
        super(nom, prix, quantiteStock, dateExpiration);
    }

    @Override
    public double calculerPrixFinal() {
        return getPrix() * 0.7;
    }

    @Override
    public String getTypeMedicament() {
        return "Générique";
    }
}