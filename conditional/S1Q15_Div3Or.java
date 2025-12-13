import java.util.Scanner;
public class S1Q15_Div3Or {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println((n % 3 == 0 || n % 7 == 0) ? "Yes" : "No");
    }
}
