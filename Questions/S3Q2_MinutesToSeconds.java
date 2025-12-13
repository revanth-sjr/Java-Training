import java.util.Scanner;
public class S3Q2_MinutesToSeconds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int min = sc.nextInt();

        if (min >= 0)
            System.out.println(min * 60);
        else
            System.out.println("Invalid Input");
    }
}