public class Main {

    public static void main(String[] args) {

        // Création des comptes
        CheckingAccount checking =
                new CheckingAccount("CHK001", 2500, 1000);

        SavingsAccount savings =
                new SavingsAccount("SAV001", 5000, 3.5);

        COD cod =
                new COD("COD001", 10000, 12);

        // Affichage des informations
        System.out.println(" Checking Account ");
        checking.displayCheckingAccount();

        System.out.println("\nSavings Account ");
        savings.displaySavingsAccount();

        System.out.println("\n COD Account ");
        cod.displayCOD();
    }
}
