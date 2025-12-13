import java.util.Scanner;

public class S1Q60_MobileDataUsage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int usage = sc.nextInt();

        if (usage < 30)
            System.out.println("Low Data");
        else if (usage <= 70)
            System.out.println("Half Consumed");
        else
            System.out.println("Data Over");
    }
}
