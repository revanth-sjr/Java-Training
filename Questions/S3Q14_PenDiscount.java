import java.util.Scanner;

public class S3Q14_PenDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pens = sc.nextInt();   // Total pens
        int price = sc.nextInt();  // Price per pen    // 10 // 4  //1 free =10 /5

        if (pens > 0 && price > 0) {
            int free = (pens / 5)*2;
            int payPens = pens - free;
            System.out.println(payPens * price);
        } else {
            System.out.println("Invalid Input");
        }
    }
}
