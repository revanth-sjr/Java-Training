import java.util.Scanner;
public class S2Q4_area_of_circle {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        double radius = sc.nextInt();
        double area = Math.PI*radius*radius;

        System.out.println("Area of the circle: " + area);
    }
}
