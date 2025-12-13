import java.util.Scanner;
public class S1Q18_DigitType {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println((n >= 0 && n <= 9) ? "Single Digit"
                : (n >= 10 && n <= 99) ? "Two Digit"
                : (n >= 100 && n <= 999) ? "Three Digit"
                : "More Digits");
    }
}
