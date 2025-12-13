import java.util.Scanner;
public class S3Q4_Distance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double speed = sc.nextDouble();
        double time = sc.nextDouble();

        if (speed > 0 && time > 0)
            System.out.println(speed * time);
        else
            System.out.println("Invalid Input");
    }
}

