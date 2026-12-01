package Number_System;

import java.util.Scanner;

public class power_of_4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int position = 0;

        if (n <= 0 || (n & (n - 1)) != 0) {
            System.out.println(n + " is not power of 4");
        }
        else {
            while (n > 1) {
                n >>= 1;
                position++;
            }

            if (position % 2 == 0) {
                System.out.println("It is power of 4");
            }
            else {
                System.out.println("It is not power of 4");
            }
        }

        sc.close();
    }
}