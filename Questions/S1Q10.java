import java.util.Scanner;
public class S1Q10 {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        int a = sc.nextInt();
        int l = a%10;
        int f = a/100;
        int b = f + l;
        System.out.println("Sum of first and last digit of the given number: " + b);
    }
}
