import java.util.Scanner;
public class S1Q20 {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        System.out.print("Enter you mark of the exam:");
        int a = sc.nextInt();

        if(a>= 90)
            System.out.println("Grade: A");
        else if(a>=80)
            System.out.println("Grade: B");
        else if(a>=70)
            System.out.println("Grade: C");
        else if(a>=60)
            System.out.println("Grade: D");
        else if(a>=40)
            System.out.println("Grade: E");
        else
            System.out.println("Grade: F");

    }
}
