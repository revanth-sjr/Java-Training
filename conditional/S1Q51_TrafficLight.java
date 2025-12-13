import java.util.Scanner;

public class S1Q51_TrafficLight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String color = sc.next();

        if (color.equals("Red"))
            System.out.println("Stop");
        else if (color.equals("Yellow"))
            System.out.println("Ready");
        else if (color.equals("Green"))
            System.out.println("Go");
        else
            System.out.println("Invalid Color");
    }
}
