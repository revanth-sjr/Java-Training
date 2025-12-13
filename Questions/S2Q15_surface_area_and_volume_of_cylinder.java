import java.util.Scanner;

public class S2Q15_surface_area_and_volume_of_cylinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radius and height of the cylinder: ");
        double r = sc.nextDouble();
        double h = sc.nextDouble();

        double surfaceArea = 2 * Math.PI * r * (r + h);
        double volume = Math.PI * r * r * h;

        System.out.println("Surface Area of Cylinder is: " + surfaceArea);
        System.out.println("Volume of Cylinder is: " + volume);

        sc.close();
    }
}
