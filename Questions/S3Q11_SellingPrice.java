import java.util.Scanner;

public class S3Q11_SellingPrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double cp = sc.nextDouble();      // Cost Price
        double profit = sc.nextDouble(); // Profit

        if (cp > 0 && profit >= 0)
            System.out.println(cp + profit);
        else
            System.out.println("Invalid Input");
    }
}
