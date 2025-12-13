import java.util.Scanner;
public class S2Q13_surface_area_and_volume_of_a_cuboid {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        System.out.print("Enter  the length , breadth and height of the cuboid: ");
        int l = sc.nextInt();
        int w = sc.nextInt();
        int h = sc.nextInt();
        double surfacearea =(  2 * (l * w + l * h + w * h) );
        double volume = (l * w * h);
        System.out.print("Surface Area of Cuboid is: " + surfacearea);
        System.out.println("\nVolume of Cuboid is: " + volume);
    }
}