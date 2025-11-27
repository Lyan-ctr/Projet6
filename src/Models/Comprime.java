package Models;
public class Comprime extends Medicament {

        private double dosageMg;
        private int nbComprimeParBoite;
        private String forme; // ex: rond, ovale

        public Comprime(String nomCommercial, String code, double prix, String dateExpiration,
                        int stock, String laboratoire,
                        double dosageMg, int nbComprimeParBoite, String forme) {
            super(nomCommercial, code, prix, dateExpiration, stock,  laboratoire);
            this.dosageMg = dosageMg;
            this.nbComprimeParBoite = nbComprimeParBoite;
            this.forme = forme;
        }
        @Override
        public void afficherInfosSpecifiques() {
            System.out.println("Type : Comprimé");
            System.out.println("Dosage : " + dosageMg + " mg");
            System.out.println("Nombre par boîte : " + nbComprimeParBoite);
            System.out.println("Forme : " + forme);
        }

        // Getters/Setters si besoin
        public double getDosageMg() { return dosageMg; }
        public void setDosageMg(double dosageMg) { this.dosageMg = dosageMg; }
    }

