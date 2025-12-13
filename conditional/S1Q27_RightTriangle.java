import java.util.Scanner;
public class S1Q27_RightTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        System.out.println((a*a + b*b == c*c || b*b + c*c == a*a || a*a + c*c == b*b) ? "Right Triangle" : "Not Right Triangle");
    }
}
