import java.util.Scanner;

public class S1Q41_MiniATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        int bal = 10000;

        switch (choice) {
            case 1: System.out.println("Balance: " + bal); break;
            case 2: System.out.println("Withdraw"); break;
            case 3: System.out.println("Deposit"); break;
            default: System.out.println("Invalid Choice");
        }
    }
}

