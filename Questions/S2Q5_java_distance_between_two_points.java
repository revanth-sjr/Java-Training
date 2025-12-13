import java.util.Scanner;

public class S2Q5_java_distance_between_two_points {
        public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);

        System.out.print("Enter x1: ");
        double x1 = sc.nextInt();
        System.out.print("Enter y1: ");
        double y1= sc.nextInt();
        System.out.print("Enter x2: ");
        double x2 = sc.nextInt();
        System.out.print("Enter y2:");
        double y2 = sc.nextInt();
        double distance = Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2));

        System.out.println("The distance between two points is: "+ distance);
    }
}
