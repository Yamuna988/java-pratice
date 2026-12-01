package Number_System;

import java.util.Scanner;

public class binary_octal {

    public static int binary_decimal(String binary) {

        int decimal = 0;
        int power = 0;

        for (int i = binary.length() - 1; i >= 0; i--) {

            char c = binary.charAt(i);

            decimal = decimal + ((int) c - (int) '0') * (int) Math.pow(2, power++);
        }

        return decimal;
    }

    public static int binary_octal(String binary) {

        int decimal = binary_decimal(binary);
        int octal = 0;
        int power = 1;

        while (decimal > 0) {

            int rem = decimal % 8;

            octal = octal + rem * power;

            decimal = decimal / 8;

            power = power * 10;
        }

        return octal;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a binary number: ");
        String binary = sc.nextLine();

        System.out.println("Decimal representation: " + binary_decimal(binary));

        System.out.println("Octal representation: " + binary_octal(binary));

        sc.close();
    }
}