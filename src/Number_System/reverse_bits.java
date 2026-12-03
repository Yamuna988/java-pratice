package Number_System;

import java.util.Scanner;

public class reverse_bits {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();
	    	int rev = 0;
	        while(num >0)
	        {
	        	int lastbit = num & 1;
	        	rev = (rev << 1) | lastbit;
	        	num = num >> 1;
	        }
	        System.out.println("Reverse of the bits: " + rev);

}
}
