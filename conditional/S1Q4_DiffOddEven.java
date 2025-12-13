import java.util.Scanner;
public class S1Q4_DiffOddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int diff = a - b;
        System.out.println((diff % 2 == 0) ? "Even" : "Odd");
    }
}
