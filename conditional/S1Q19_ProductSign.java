import java.util.Scanner;
public class S1Q19_ProductSign {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println((a * b > 0) ? "Positive" : "Negative or Zero");
    }
}

