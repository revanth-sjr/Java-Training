import java.util.Scanner;
public class S1Q26_TriangleType {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        System.out.println((a == b && b == c) ? "Equilateral"
                : (a == b || b == c || a == c) ? "Isosceles"
                : "Scalene");
    }
}
