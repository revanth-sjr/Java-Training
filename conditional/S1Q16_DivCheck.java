import java.util.Scanner;
public class S1Q16_DivCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println((n % 2 == 0 && n % 5 == 0 && n % 8 != 0) ? "Yes" : "No");
    }
}
