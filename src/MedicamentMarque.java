import java.time.LocalDate;
import java.util.Date;

public class MedicamentMarque extends Medicament {

    private String laboratoire;

    public MedicamentMarque(String nom, double prix, int quantiteStock, LocalDate dateExpiration, String laboratoire) {
        super(nom, prix, quantiteStock, dateExpiration);
        this.laboratoire = laboratoire;
    }

    public String getLaboratoire() {
        return laboratoire;
    }

    public void setLaboratoire(String laboratoire) {
        this.laboratoire = laboratoire;
    }

    @Override
    public double calculerPrixFinal() {
        return getPrix() * 1.15;
    }

    @Override
    public String getTypeMedicament() {
        return "Marque";
    }
}