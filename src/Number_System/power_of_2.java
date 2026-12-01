package Number_System;

import java.util.Scanner;

public class power_of_2 {
	  public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int n = sc.nextInt();
	        if(n>=0 && (n&(n-1))==0)
	        {
	        	System.out.println(n + " is power of 2");
	        }
	        else
	        {
	        	System.out.println(n + " is not power of 2");
	        }
}
}

//PERFORM BITWISE OPERATION BETWEEN NUMBER AND NUMBER-1
//IF IT 0 THEN IT IS POWER OF 2