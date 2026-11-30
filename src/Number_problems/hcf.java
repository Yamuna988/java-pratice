package Number_problems;
import java.util.Scanner;
public class hcf {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        int a = sc.nextInt();
        System.out.print("Enter 2nd number: ");
        int b = sc.nextInt();
        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }
        System.out.println("HCF is : " + a);
        sc.close();
    }
}