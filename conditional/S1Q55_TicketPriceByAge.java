import java.util.Scanner;

public class S1Q55_TicketPriceByAge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        if (age < 12)
            System.out.println("Ticket Price: 50");
        else if (age < 60)
            System.out.println("Ticket Price: 100");
        else
            System.out.println("Ticket Price: 70");
    }
}
