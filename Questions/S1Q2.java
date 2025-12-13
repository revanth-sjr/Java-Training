import java.util.Scanner;
public class S1Q2 {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sub = a-b;

        System.out.println("Difference: " + ((sub < 0)?-sub:sub));
    }
}
