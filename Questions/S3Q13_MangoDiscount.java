import java.util.Scanner;

public class S3Q13_MangoDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("No of mangoes: ");
        double mangoes = sc.nextInt();
        System.out.print("Price of Mango: ");
        double price = sc.nextDouble();
        if(mangoes > 0 && price > 0) {
            double free = (mangoes/4);
            double payable = mangoes - free;
            double total = payable * price;
            System.out.printf("Total Price: %2f\n", total);
        }
    }
}