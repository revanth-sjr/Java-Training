import java.util.Scanner;
public class S3Q9_SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double p = sc.nextDouble();
        double r = sc.nextDouble();
        double t = sc.nextDouble();

        if (p > 0 && r > 0 && t > 0)
            System.out.println((p * r * t) / 100);
        else
            System.out.println("Invalid Input");
    }
}
