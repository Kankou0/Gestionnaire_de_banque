public class SavingsAccount extends BankAccount {

    private double tauxInterêt;

    public SavingsAccount(String account, double balance, double tauxInterêt ) {
        super(account, balance);
        this.tauxInterêt = tauxInterêt;
    }

    public void displaySavingsAccount() {
        displayInfo();
        System.out.println("Taux d'intérêt : " + tauxInterêt + "%");
    }
}
