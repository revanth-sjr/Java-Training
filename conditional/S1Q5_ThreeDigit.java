import java.util.Scanner;
public class S1Q5_ThreeDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println((n >= 100 && n <= 999) ? "Yes" : "No");
    }
}
