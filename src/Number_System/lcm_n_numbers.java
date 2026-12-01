package Number_System;

import java.util.Scanner;

public class lcm_n_numbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter no. of terms: ");
        int n = sc.nextInt();
        System.out.print("Enter number: ");

        int lcm = 1;

        for (int i = 1; i <= n; i++) {
            
            int num = sc.nextInt();

            int max = lcm > num ? lcm : num;

            while (true) {
                if (max % lcm == 0 && max % num == 0) {
                    lcm = max;
                    break;
                }
                max++;
            }
        }

        System.out.println("LCM = " + lcm);
        sc.close();
    }
}