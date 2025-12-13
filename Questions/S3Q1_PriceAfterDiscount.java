import java.util.Scanner;
public class S3Q1_PriceAfterDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double price = sc.nextDouble();
        double discount;

        if (price >= 1000)
            discount = price * 10 / 100;
        else
            discount = price * 5 / 100;

        System.out.println(price - discount);
    }
}
