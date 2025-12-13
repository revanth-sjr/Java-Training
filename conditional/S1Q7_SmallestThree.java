import java.util.Scanner;
public class S1Q7_SmallestThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        int s = (a < b) ? ((a < c) ? a : c) : ((b < c) ? b : c);
        System.out.println(s);
    }
}
