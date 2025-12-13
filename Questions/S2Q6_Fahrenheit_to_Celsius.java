import java.util.Scanner;

public class S2Q6_Fahrenheit_to_Celsius {
    public static void main(String[] args) {
    Scanner  sc = new Scanner(System.in);
    System.out.print("Enter temperature in Fahrenheit: ");
    double f = sc.nextInt();
    double celcius = (f - 32) * 5/9;

    System.out.printf("%f is the fahrenheat temperature equalent to %.2f in celcius\n",f,celcius);

    }
}
