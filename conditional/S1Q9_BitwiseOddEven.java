import java.util.Scanner;
public class S1Q9_BitwiseOddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(((n & 1) == 0) ? "Even" : "Odd");
    }
}
