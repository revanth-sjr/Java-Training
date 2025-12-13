import java.util.Scanner;

public class S1Q44_SeniorCitizenCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        if (age >= 60)
            System.out.println("Senior Citizen");
        else
            System.out.println("Not a Senior Citizen");
    }
}
