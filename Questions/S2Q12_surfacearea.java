import java.util.Scanner;
public class S2Q12_surfacearea {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        System.out.print("Enter the length of the side: ");
        int a = sc.nextInt();
        double surface_area = 6 * (a * a);
        double volume = a * a * a;
        double perimeter = 12 * a;
        System.out.print("Surface_area: "+surface_area+"\nVolume: "+volume+"\nperimeter: "+perimeter+"\n");
    }
}
