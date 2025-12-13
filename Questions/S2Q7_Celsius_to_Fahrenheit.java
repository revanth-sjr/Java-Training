import java.util.Scanner;

public class S2Q7_Celsius_to_Fahrenheit {
    public static void main(String[] args) {
    Scanner  sc = new Scanner(System.in);
    System.out.print("Enter temperature in Celcius: ");
    double c = sc.nextInt();
    double fahrenheat = (c * 1.8) + 32;

    System.out.printf("%f is the Celcius temperature equalent to %.2f in Fahrenheat\n",c,fahrenheat);

    }  
}
