import java.util.Scanner;

public class S1Q58_TicketPriceByDay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String day = sc.next();

        if (day.equals("Saturday") || day.equals("Sunday"))
            System.out.println("Weekend Price: 150");
        else
            System.out.println("Weekday Price: 100");
    }
}
