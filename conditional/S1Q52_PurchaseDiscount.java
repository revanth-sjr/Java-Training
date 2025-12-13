import java.util.Scanner;

public class S1Q52_PurchaseDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();

        if (amount >= 5000)
            System.out.println(amount * 0.7);
        else if (amount >= 3000)
            System.out.println(amount * 0.85);
        else
            System.out.println(amount);
    }
}
