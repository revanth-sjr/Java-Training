// package day2;
import java.util.Scanner;
public class S1Q11{
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        int a = sc.nextInt();  
        int b = a / 100;
        int c = b * 100;
        int d=a-c;
        int f = d /10;
        System.out.println("The middle digit is: " + f);
    }
}

