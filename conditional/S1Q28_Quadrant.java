import java.util.Scanner;
public class S1Q28_Quadrant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt(), y = sc.nextInt();
        System.out.println((x > 0 && y > 0) ? "1st Quadrant"
                : (x < 0 && y > 0) ? "2nd Quadrant"
                : (x < 0 && y < 0) ? "3rd Quadrant"
                : "4th Quadrant");
    }
}
