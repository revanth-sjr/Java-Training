import java.util.Scanner;
public class S3Q8_Cakes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int perDay = sc.nextInt();
        int days = sc.nextInt();

        if (perDay > 0 && days > 0)
            System.out.println(perDay * days);
        else
            System.out.println("Invalid Input");
    }
}
