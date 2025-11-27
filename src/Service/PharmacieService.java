package Service;
import Models.Comprime;
import Models.Sirop;
import Models.*;
import Repository.MedicamentRepository;
import java.util.List;

public class PharmacieService {
    private MedicamentRepository repo;

    public PharmacieService() {
        this.repo = new MedicamentRepository() {
            @Override
            public void save(List<Medicament> medicaments) {

            }

            @Override
            public List<Medicament> laod() {
                return List.of();
            }
        };
        // Optionnel : charger quelques données de démonstration
        chargerExemples();
    }
    private void chargerExemples() {
        repo.ajouter(new Comprime("Paracetamol", "C001", 3.5, "2026-12-01", 50, "PharmaLab", 500, 16, "ronde"));
        repo.ajouter(new Sirop("Sirop Miel", "S101", 6.0, "2025-05-01", 30, "MedicPlus", 200, "Fraise", 10));
        repo.ajouter(new Pommande.Pommade("Dermacare", "P555", 4.5, "2027-01-10", 20, "DermLabs", 30, "Peau"));
    }

    // Create
    public void ajouterMedicament(Medicament m) {
        if (repo.existe(m.getCode())) {
            System.out.println("Erreur : un médicament avec ce code existe déjà.");
            return;
        }
        repo.ajouter(m);

        System.out.println("Médicament ajouté avec succès.");
    }

    // Read all
    public void afficherTous() {
        List<Medicament> liste = repo.listerTous();
        if (liste.isEmpty()) {
            System.out.println("Aucun médicament en stock.");
            return;
        }
        for (Medicament m : liste) {
            m.afficher(); // polymorphisme : appelle la méthode spécifique
        }
    }

    // Read one
    public void afficherParCode(String code) {
        Medicament m = repo.rechercherParCode(code);
        if (m == null) {
            System.out.println("Aucun médicament trouvé pour le code : " + code);
            return;
        }
        m.afficher();
    }
    public void mettreAJourPrix(String code, double nouveauPrix) {
        Medicament m = repo.rechercherParCode(code);
        if (m == null) {
            System.out.println("Code introuvable.");
            return;
        }
        m.setPrix(nouveauPrix);
        System.out.println("Prix mis à jour.");
    }

    public void mettreAJourStock(String code, int nouveauStock) {
        Medicament m = repo.rechercherParCode(code);
        if (m == null) {
            System.out.println("Code introuvable.");
            return;
        }
        m.setStock(nouveauStock);
        System.out.println("Stock mis à jour.");
    }

    // Delete
    public void supprimer(String code) {
        if (repo.supprimerParCode(code)) {
            System.out.println("Médicament supprimé.");
        } else {
            System.out.println("Suppression échouée : code introuvable.");
        }
    }
}
