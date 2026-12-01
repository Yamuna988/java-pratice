package Number_System;

import java.util.Scanner;

public class evil_number {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int temp = num;
        int count = 0;

        while (temp > 0) {

            int rem = temp % 2;

            if (rem == 1) {
                count++;
            }

            temp = temp / 2;
        }

        if (count % 2 == 0) {
            System.out.println("Evil Number");
        }
        else {
            System.out.println("Odious Number");
        }

        sc.close();
    }
}

//BINARY REPRESENTATION OF A NUMBER
//EVEN NO.OF 1'S = EVIL NUMBER
//ODD NO.OF 1'S = ODIOUS NUMBER