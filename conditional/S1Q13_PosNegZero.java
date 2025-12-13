import java.util.Scanner;
public class S1Q13_PosNegZero {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            System.out.println((n > 0) ? "Positive" : (n < 0) ? "Negative" : "Zero");
        }
    }
}
