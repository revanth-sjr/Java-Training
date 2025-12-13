import java.util.Scanner;
public class S1Q34_YearDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int y = sc.nextInt();
        System.out.println((y / 100 == y % 100) ? "Equal" : "Not Equal");
    }
}
