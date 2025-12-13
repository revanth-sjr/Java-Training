import java.util.Scanner;
public class S3Q5_KmToMeters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double km = sc.nextDouble();

        if (km >= 0)
            System.out.println(km * 1000);
        else
            System.out.println("Invalid Input");
    }
}
