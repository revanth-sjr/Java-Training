import java.util.Scanner;
public class S1Q9 {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        int a = sc.nextInt();
        int r = a/10;
        System.out.println("Except last digit of the given number: "+ r);
    }
}
