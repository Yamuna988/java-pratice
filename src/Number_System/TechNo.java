package Number_System;

import java.util.Scanner;

public class TechNo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int temp = num;
        int count = 0;
        int sum = 0;

        // Counting digits
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        // Tech number must have even number of digits
        if (count % 2 == 0) {

            int divisor = 1;

            for (int i = 1; i <= count / 2; i++) {
                divisor = divisor * 10;
            }

            int firstpart = num % divisor;
            int secondpart = num / divisor;

            sum = firstpart + secondpart;

            if (sum * sum == num) {
                System.out.println("Tech number");
            }
            else {
                System.out.println("Not Tech number");
            }

        }
        else {
            System.out.println("Not a Tech number");
        }

        sc.close();
    }
}

//TAKE NUMBER IT SHOULD BE EVEN 
//DIVIDE INTO 2 EQUAL PARTS AND ADD THEM
//SQUARE OF THAT NUMBER = ORIGINAL NUMBER