public class Lab_04_03_MonthlyCCBalance {
    public static void main(String[] args) {

        double balance = 5000.00;
        double interestRate = 0.17;
        double interestMonth1 = balance * interestRate;
        double balanceAfterMonth1 = balance + interestMonth1;
        double interestMonth2 = balanceAfterMonth1 * interestRate;
        double balanceAfterMonth2 = balanceAfterMonth1 + interestMonth2;

        System.out.println("Starting balance: $" + balance);
        System.out.println("Interest after one month at 17%: $" + interestMonth1);
        System.out.println("Balance after one month: $" + balanceAfterMonth1);
        System.out.println("Interest after two months at 17%: $" + interestMonth2);
        System.out.println("Balance after two months: $" + balanceAfterMonth2);
    }
}