import java.util.Scanner;

public class S3Q12_CostPrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double sp = sc.nextDouble();   
        double loss = sc.nextDouble(); 

        if (sp > 0 && loss >= 0)
            System.out.println(sp + loss);  //100 + 10
        else
            System.out.println("Invalid Input");
    }
}
