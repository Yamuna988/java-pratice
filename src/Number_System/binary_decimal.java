package Number_System;

import java.util.Scanner;

public class binary_decimal {

    public static int binary_decimal(String binary) {

        int decimal = 0;
        int power = 0;

        for (int i = binary.length() - 1; i >= 0; i--) {

            char c = binary.charAt(i);

            decimal = decimal + ((int) c - (int) '0') * (int) Math.pow(2, power++);

        }

        return decimal;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a binary number: ");
        String binary = sc.nextLine();

        System.out.println("Decimal representation: " + binary_decimal(binary));

        sc.close();
    }
}