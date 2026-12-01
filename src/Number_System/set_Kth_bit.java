package Number_System;

import java.util.Scanner;

public class set_Kth_bit {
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
	        	n = n|(1<<k);
	        System.out.println("After changing the bits: " + n);
}
}



//TAKE THE NUMBER AND THE POSITION TO CHANGE 
//TAKE 1 IN BINARY WAY AND PERFORM LEFT SHIFT << OF THE POSITION THAT IS GIVEN
//THEN PEROFRM OR OPERATION WITH THE NUMBER AND THE LEFTSHITED NUMBER