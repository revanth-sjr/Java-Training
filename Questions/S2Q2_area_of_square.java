import java.util.Scanner;
public class S2Q2_area_of_square {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        System.out.print("Enter side of the square: ");
        int a = sc.nextInt();
        int area = a * a;
        System.out.println("Area of square: " + area);
    }
}