package Models;

public class Pommande {
    public Pommande(String nom, String code, double prix, String exp, int stock, String lab, double quant, String zone) {
    }

    public static class Pommade extends Medicament {

        private double quantiteGr;
        private String zoneApplication;

        public Pommade(String nomCommercial, String code, double prix, String dateExpiration,
                       int stock, String laboratoire,
                       double quantiteGr, String zoneApplication) {
            super(nomCommercial, code, prix, dateExpiration, stock, laboratoire);
            this.quantiteGr = quantiteGr;
            this.zoneApplication = zoneApplication;
        }

        @Override
        public void afficherInfosSpecifiques() {
            System.out.println("Type : Pommade");
            System.out.println("Quantité : " + quantiteGr + " g");
            System.out.println("Zone d'application : " + zoneApplication);
        }
    }
}
