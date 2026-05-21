public class CheckingAccount extends BankAccount {

    private double limit;

    public CheckingAccount(String account, double balance, double limit) {
        super(account, balance);
        this.limit = limit;
    }

    public void displayCheckingAccount() {
        displayInfo();
        System.out.println("Limite : " + limit);
    }
}