import java.util.Scanner;
public class S2Q3_area_of_triangle {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        System.out.print("Enter the length of the triangle: ");
        int l = sc.nextInt();
        System.out.print("Enter the breadth of the triangle: ");
        int b = sc.nextInt();
        int area = 1/2*(l*b);

        System.out.println("Area of triangle: "+ area);
    }
}   
    