package Repository;
import Models.Medicament;
import java.util.ArrayList;
import java.util.List;
public abstract class MedicamentRepository {
        private List<Medicament> stock = new ArrayList<>();

        // Create
        public void ajouter(Medicament m) {
            stock.add(m);
        }

    // Read all
    public List<Medicament> listerTous() {
        return stock;
    }

    // Read by code
    public Medicament rechercherParCode(String code) {
        for (Medicament m : stock) {
            if (m.getCode().equalsIgnoreCase(code)) return m;
        }
        return null;
    }
    public boolean supprimerParCode(String code) {
        Medicament m = rechercherParCode(code);
        if (m != null) {
            stock.remove(m);
            return true;
        }
        return false;
    }

    // Méthode utilitaire : vérifier si le code existe
    public boolean existe(String code) {
        return rechercherParCode(code) != null;
    }

    public abstract void save(List<Medicament> medicaments);

    public abstract List<Medicament>laod();
}


