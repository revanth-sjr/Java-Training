import java.util.Scanner;
public class S3Q7_Candies {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double candies = sc.nextDouble();
        double people = sc.nextDouble();

        if (people > 0)
            System.out.println(candies / people);
        else
            System.out.println("Invalid Input");
    }
}
