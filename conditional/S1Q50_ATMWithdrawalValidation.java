import java.util.Scanner;
public class S1Q50_ATMWithdrawalValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        int balance = 10000;

        if (amount <= balance && amount % 100 == 0)
            System.out.println("Withdrawal Successful");
        else
            System.out.println("Invalid Withdrawal");
    }
}
