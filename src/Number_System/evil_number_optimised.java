package Number_System;

import java.util.Scanner;

public class evil_number_optimised {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int temp = num;
        int count = 0;

        while (temp > 0) 
        {
        	if((temp &  1) == 1)
        	{
        		count++;
        	}
        	temp = temp>>1;
        }
        if(count%2==0)
        {
        	System.out.println("Evil number");
        }
        else
        {
        	System.out.println("Not evil number");
        }
        
}
}
