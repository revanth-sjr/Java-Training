import java.util.Scanner;
public class S1Q36_MonthDays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        System.out.println((m==1||m==3||m==5||m==7||m==8||m==10||m==12)?"31 Days"
                :(m==4||m==6||m==9||m==11)?"30 Days"
                :(m==2)?"28/29 Days":"Invalid Month");
    }
}
