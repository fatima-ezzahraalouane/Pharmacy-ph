import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
       Pharmacie pharmacie = new Pharmacie();
       pharmacie.ajouterMedicament(new MedicamentGenerique("paracetamol", 20.20, 15, LocalDate.of(2026, 10, 26)));
        pharmacie.ajouterMedicament(new MedicamentGenerique("dolipran", 40.20, 45, LocalDate.of(2026, 10, 26)));

        pharmacie.ajouterMedicament(new MedicamentMarque("paracetamol", 20.20, 15, LocalDate.of(2026, 10, 26), "fati"));

        System.out.println("inventaire complet");
        pharmacie.afficherInventaire();


    }
}





