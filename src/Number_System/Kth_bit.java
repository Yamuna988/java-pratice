package Number_System;

import java.util.Scanner;

public class Kth_bit {
	  public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int n = sc.nextInt();
	        System.out.print("Enter bit position: ");
	        int k = sc.nextInt();
	        if(k<0 || k>=32)
	        {
	        	System.out.println("Invalid position");
	        }
	        else
	        {
	        	int bit = (n>>k) & 1;
	        	System.out.println("The kth bit :" + bit);
	        }
	       
}
}



//TAKE NUMBER AND FIND WHICH BIT WE WANT
//BRING THAT BIT TO LAST USING RIGHT SHIFT OPERRATION >>
//THEN PERFORM & OPERATION WITH THAT RIGHT SHIFT NUMBER AND 1
//LAST DIGIT IS THE O/P