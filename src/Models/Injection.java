package Models;
    public class Injection extends Medicament {

        private double volumeDoseMl;
        private String voieAdministration;

        public Injection(String nomCommercial, String code, double prix, String dateExpiration,
                         int stock, String laboratoire,
                         double volumeDoseMl, String voieAdministration) {
            super(nomCommercial, code, prix, dateExpiration, stock, laboratoire);
            this.volumeDoseMl = volumeDoseMl;
            this.voieAdministration = voieAdministration;
        }
        @Override
        public void afficherInfosSpecifiques() {
            System.out.println("Type : Injection");
            System.out.println("Volume par dose : " + volumeDoseMl + " ml");
            System.out.println("Voie d'administration : " + voieAdministration);
        }
    }

