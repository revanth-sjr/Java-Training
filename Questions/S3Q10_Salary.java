import java.util.Scanner;

public class S3Q10_Salary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double basic = sc.nextDouble();
        double hra = sc.nextDouble();
        double da = sc.nextDouble();

        if (basic > 0)
            System.out.println(basic + hra + da);
        else
            System.out.println("Invalid Salary");
    }
}

