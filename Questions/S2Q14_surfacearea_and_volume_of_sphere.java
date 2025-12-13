import java.util.Scanner;

public class S2Q14_surfacearea_and_volume_of_sphere {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length, breadth and height of the cuboid: ");
        int l = sc.nextInt();
        int w = sc.nextInt();
        int h = sc.nextInt();

        double surfaceArea = 2 * (l * w + l * h + w * h);
        double volume = l * w * h;

        System.out.println("Surface Area of Cuboid is: " + surfaceArea);
        System.out.println("Volume of Cuboid is: " + volume);

        sc.close();
    }
}
