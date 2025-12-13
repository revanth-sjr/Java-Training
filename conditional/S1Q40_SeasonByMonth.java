import java.util.Scanner;

public class S1Q40_SeasonByMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();

        switch (m) {
            case 12, 1, 2 -> System.out.println("Winter");
            case 3, 4, 5 -> System.out.println("Summer");
            case 6, 7, 8 -> System.out.println("Rainy");
            case 9, 10, 11 -> System.out.println("Autumn");
            default -> System.out.println("Invalid Month");
        }
    }
}
