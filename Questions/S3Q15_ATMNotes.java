import java.util.Scanner;

public class S3Q15_ATMNotes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int amount = sc.nextInt();

        if (amount > 0) {
            System.out.println("2000 : " + amount / 2000);
            amount %= 2000;

            System.out.println("500  : " + amount / 500);
            amount %= 500;

            System.out.println("100  : " + amount / 100);
        } else {
            System.out.println("Invalid Amount");
        }
    }
}
