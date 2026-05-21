public class BankAccount {

    // Attributs protégés accessibles aux classes filles
    protected String account;
    protected double balance;

    // Constructeur
    public BankAccount(String account, double balance) {
        this.account = account;
        this.balance = balance;
    }

    // Méthode d'affichage
    public void displayInfo() {
        System.out.println("Compte : " + account);
        System.out.println("Solde : " + balance);
    }
}