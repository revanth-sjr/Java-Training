import java.util.Scanner;
public class S1Q21_Vowel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        System.out.println("aeiouAEIOU".indexOf(ch) != -1 ? "Vowel" : "Consonant");
    }
}
