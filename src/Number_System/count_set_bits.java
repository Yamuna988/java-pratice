package Number_System;

import java.util.Scanner;

public class count_set_bits {
	  public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();
	        int count = 0;
	        while(num>0)
	        {
	        	if((num&1)==1)
	        	{
	        		count++;
	        	}
	        	num >>= 1;
	        }
	        System.out.println("The number of set bits is : "+ count);
}
}




//FIRST PERFORM & OPERATION BETWEEN NUMBER AND 1 
//CHECK LAST DIGIT IF IT 1 THEN COUNT++ IF 0 THEN DO NOTHING
//THE PERFORM RIGHT SHIFT AND AGAIN PERFORM & OPERATION WITH 1
//PERFORM UNTIL NUMBER>0