import java.util.Scanner;
public class S1Q22_CharType {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);

        System.out.println((ch >= 'A' && ch <= 'Z') ? "Uppercase"
                : (ch >= 'a' && ch <= 'z') ? "Lowercase"
                : (ch >= '0' && ch <= '9') ? "Digit"
                : "Special Symbol");
    }
}
