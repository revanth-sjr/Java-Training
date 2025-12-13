import java.util.Scanner;
public class S1Q12 {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        int a = sc.nextInt();

        System.out.println("Absalute Value: " + ((a < 0)?-a:a));
    }
}
