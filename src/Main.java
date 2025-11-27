import Models.Injection;
import Models.Sirop;
import Models.*;
import Service.PharmacieService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PharmacieService service = new PharmacieService(); // service initialisé avec quelques exemples

            int choix;
            do {
                afficherMenu();
                System.out.print("Choix : ");
                while (!sc.hasNextInt()) {
                    System.out.print("Saisis un nombre : ");
                    sc.next();
                }
                choix = sc.nextInt();
                sc.nextLine(); // consommer fin de ligne

                switch (choix) {
                    case 1:
                        ajouterMedicamentInteractif(sc, service);
                        break;
                    case 2:
                        service.afficherTous();
                        break;
                    case 3:
                        System.out.print("Saisir le code du médicament à afficher : ");
                        String code = sc.nextLine();
                        service.afficherParCode(code);
                        break;
                    case 4:
                        System.out.print("Saisir le code du médicament à supprimer : ");
                        String codeSup = sc.nextLine();
                        service.supprimer(codeSup);
                        break;
                    case 5:
                        System.out.print("Saisir le code du médicament pour mise à jour du prix : ");
                        String codeMaj = sc.nextLine();
                        System.out.print("Nouveau prix : ");
                        double prix = lireDouble(sc);
                        service.mettreAJourPrix(codeMaj, prix);
                        break;
                    case 6:
                        System.out.print("Saisir le code du médicament pour mise à jour du stock : ");
                        String codeStock = sc.nextLine();
                        System.out.print("Nouveau stock : ");
                        int stock = lireInt(sc);
                        service.mettreAJourStock(codeStock, stock);
                        break;
                    case 0:
                        System.out.println("Sortie... Merci !");
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }

            } while (choix != 0);

            sc.close();
        }

        private static void afficherMenu() {
            System.out.println("\n=== MENU PHARMACIE ===");
            System.out.println("1. Ajouter un médicament");
            System.out.println("2. Lister tous les médicaments");
            System.out.println("3. Afficher un médicament par code");
            System.out.println("4. Supprimer un médicament par code");
            System.out.println("5. Mettre à jour le prix d'un médicament");
            System.out.println("6. Mettre à jour le stock d'un médicament");
            System.out.println("0. Quitter");
        }

        private static void ajouterMedicamentInteractif(Scanner sc, PharmacieService service) {
            System.out.println("Quel type ? 1=Comprimé  2=Sirop  3=Pommade  4=Injection");
            int type = lireInt(sc);

            System.out.print("Nom commercial : ");
            String nom = sc.nextLine();

            System.out.print("Code (unique) : ");
            String code = sc.nextLine();

            System.out.print("Prix : ");
            double prix = lireDouble(sc);

            System.out.print("Date expiration (yyyy-mm-dd) : ");
            String exp = sc.nextLine();

            System.out.print("Stock : ");
            int stock = lireInt(sc);

            System.out.print("Laboratoire : ");
            String lab = sc.nextLine();

            Medicament m = null;

            switch (type) {
                case 1:
                    System.out.print("Dosage (mg) : ");
                    double dosage = lireDouble(sc);
                    System.out.print("Nombre de comprimés par boîte : ");
                    int nb = lireInt(sc);
                    System.out.print("Forme (ex: ronde) : ");
                    String forme = sc.nextLine();
                    m = new Comprime(nom, code, prix, exp, stock, lab, dosage, nb, forme);
                    break;
                case 2:
                    System.out.print("Volume (ml) : ");
                    double vol = lireDouble(sc);
                    System.out.print("Goût : ");
                    String gout = sc.nextLine();
                    System.out.print("Quantité par dose (ml) : ");
                    double qpd = lireDouble(sc);
                    m = new Sirop(nom, code, prix, exp, stock, lab, vol, gout, qpd);
                    break;
                case 3:
                    System.out.print("Quantité (g) : ");
                    double quant = lireDouble(sc);
                    System.out.print("Zone d'application : ");
                    String zone = sc.nextLine();
                    m = new Medicament(nom, code, prix, exp, stock, lab);
                    break;
                case 4:
                    System.out.print("Volume par dose (ml) : ");
                    double vDose = lireDouble(sc);
                    System.out.print("Voie d'administration : ");
                    String voie = sc.nextLine();
                    m = new Injection(nom, code, prix, exp, stock, lab, vDose, voie);
                    break;
                default:
                    System.out.println("Type invalide.");
                    return;
            }

            service.ajouterMedicament(m);
        }

        // Helpers robustes pour lecture
        private static int lireInt(Scanner sc) {
            while (!sc.hasNextInt()) {
                System.out.print("Entrez un entier : ");
                sc.next();
            }
            int val = sc.nextInt();
            sc.nextLine();
            return val;
        }

        private static double lireDouble(Scanner sc) {
            while (!sc.hasNextDouble()) {
                System.out.print("Entrez un nombre (ex: 4.5) : ");
                sc.next();
            }
            double val = sc.nextDouble();
            sc.nextLine();
            return val;
        }
    }


