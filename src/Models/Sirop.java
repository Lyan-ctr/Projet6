package Models;
    public class Sirop extends Medicament {

        private double volumeMl;
        private String gout;
        private double quantiteParDoseMl;

        public Sirop(String nomCommercial, String code, double prix, String dateExpiration,
                     int stock, String laboratoire,
                     double volumeMl, String gout, double quantiteParDoseMl) {
            super(nomCommercial, code, prix, dateExpiration, stock, laboratoire);
            this.volumeMl = volumeMl;
            this.gout = gout;
            this.quantiteParDoseMl = quantiteParDoseMl;
        }

        @Override
        public void afficherInfosSpecifiques() {
            System.out.println("Type : Sirop");
            System.out.println("Volume : " + volumeMl + " ml");
            System.out.println("Goût : " + gout);
            System.out.println("Quantité par dose : " + quantiteParDoseMl + " ml");
        }

        // Méthode utile : calculer nombre de doses restantes
        public double calculerNbDoses() {
            if (quantiteParDoseMl == 0) return 0;
            return volumeMl / quantiteParDoseMl;
        }
}

