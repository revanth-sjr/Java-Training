import java.util.Scanner;
public class S3Q6_BytesToBits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bytes = sc.nextInt();

        if (bytes >= 0)
            System.out.println(bytes * 8);
        else
            System.out.println("Invalid Input");
    }
}
