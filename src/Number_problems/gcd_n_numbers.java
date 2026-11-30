package Number_problems;

import java.util.Scanner;

public class gcd_n_numbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();

        System.out.print("Enter number: ");
        int gcd = sc.nextInt();

        for (int i = 2; i <= n; i++) {
            int num = sc.nextInt();

            while (num != 0) {
                int rem = gcd % num;
                gcd = num;
                num = rem;
            }
        }

        System.out.println("GCD is: " + gcd);
        sc.close();
    }
}