import java.util.Scanner;

public class S1Q42_BillDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double bill = sc.nextDouble();

        if (bill >= 5000)
            System.out.println(bill * 0.8);
        else if (bill >= 3000)
            System.out.println(bill * 0.9);
        else
            System.out.println(bill);
    }
}
