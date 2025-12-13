import java.util.Scanner;

public class S2Q10_perimeter_of_triangle {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        System.out.println("Enter the value of a: ");
        int a = sc.nextInt();
        System.out.println("Enter the value of b: ");
        int b = sc.nextInt();
        System.out.println("Enter the value of c: ");
        int c = sc.nextInt();
        int perimeter = a + b + c;

        System.out.println("Perimeter of the triangle is: " + perimeter);
    }
}
