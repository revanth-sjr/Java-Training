import java.util.Scanner;
public class S1Q6 {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        System.out.print("Enter the value 1: ");
        int a = sc.nextInt();
        System.out.print("Enter the value 2: ");
        int b = sc.nextInt();
        System.out.print("Before Swaping:\nValue of a: "+a+"\nValue of b: "+b+"\n");
         int z = a;
         a = b;
         b = z;
        System.out.println("After Swaping:\nvalue of a: "+a+ "\nValue of b: "+ b +"\n");
    }
}
