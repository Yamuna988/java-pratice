package Number_System;

import java.util.Scanner;

public class number_hexadecimal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        String hex = "";

        if (num == 0) {
            hex = "0";
        }

        while (num > 0) {

            int rem = num % 16;

            if (rem < 10) {
                hex = rem + hex;
            }
            else {
                int a = rem - 10;
                hex = (char) ('A' + a) + hex;
            }

            num = num / 16;
        }

        System.out.println("In hexadecimal: " + hex);

        sc.close();
    }
}