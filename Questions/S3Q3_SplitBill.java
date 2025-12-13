import java.util.Scanner;
public class S3Q3_SplitBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double bill = sc.nextDouble();

        if (bill > 0)
            System.out.println(bill / 3);
        else
            System.out.println("Invalid Bill");
    }
}

