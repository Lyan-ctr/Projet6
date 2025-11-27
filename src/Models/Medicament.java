package Models;
public class Medicament {
    // Attributs communs (encapsulation : protected pour héritage)
    protected String nomCommercial;
    protected String code;
    protected double prix;
    protected String dateExpiration;
    protected int stock;
    protected String laboratoire;

    // Constructeur
    public Medicament(String nomCommercial, String code, double prix,
                      String dateExpiration, int stock, String lab) {
        this.nomCommercial = nomCommercial;
        this.code = code;
        this.prix = prix;
        this.dateExpiration = dateExpiration;
        this.stock = stock;
        this.laboratoire = laboratoire;
    }

    public Medicament(int i){
    }

    // Méthode abstraite : chaque sous-classe doit afficher ses infos spécifiques
    public void afficherInfosSpecifiques() {

    }

    // Méthode concrète : affiche les informations communes, puis appelle la spécifique
    public void afficher() {
        System.out.println("\n--- Médicament ---");
        System.out.println("Nom : " + nomCommercial);
        System.out.println("Code : " + code);
        System.out.println("Prix : " + prix);
        System.out.println("Expiration : " + dateExpiration);
        System.out.println("Stock : " + stock);
        System.out.println("Laboratoire : " + laboratoire);
        afficherInfosSpecifiques();
    }

    // Getters et Setters (encapsulation)
    public String getNomCommercial() { return nomCommercial; }
    public void setNomCommercial(String nomCommercial) {
        this.nomCommercial = nomCommercial; }

    public String getCode() {
        return code; }
    public void setCode(String code) {
        this.code = code; }

    public double getPrix() {
        return prix; }
    public void setPrix(double prix) {
        this.prix = prix; }

    public String getDateExpiration() {
        return dateExpiration; }
    public void setDateExpiration(String dateExpiration) {
        this.dateExpiration = dateExpiration; }

    public int getStock() {
        return stock; }
    public void setStock(int stock) {
        this.stock = stock; }

    public String getLaboratoire() {
        return laboratoire; }
    public void setLaboratoire(String laboratoire) {
        this.laboratoire = laboratoire; }
}

