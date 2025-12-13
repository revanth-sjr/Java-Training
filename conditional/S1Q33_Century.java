import java.util.Scanner;
public class S1Q33_Century {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int y = sc.nextInt();
        System.out.println((y % 100 == 0) ? "Century Year" : "Not Century Year");
    }
}
