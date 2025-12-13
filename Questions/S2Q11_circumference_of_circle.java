import java.util.Scanner;

public class S2Q11_circumference_of_circle {
    public static void main(String[] args) {
        final double pi = 3.14;
        Scanner  sc = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        int r = sc.nextInt();
        double circumference = 2 * pi * r;
 

        System.out.println("Circumference of thee circle is: "+ circumference);
    }
}
