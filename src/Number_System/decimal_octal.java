package Number_System;

import java.util.Scanner;

public class decimal_octal {
	public static void main(String[] args) {

	    Scanner sc = new Scanner(System.in);

	    System.out.print("Enter a decimal number: ");
	    int num = sc.nextInt();
	    String octal =" ";
	    int temp =num;
	    while(temp>0)
	    {
	    	int rem = temp % 8;
	    	octal = rem +octal;
	    	temp = temp/8;
	    }
	    System.out.println("octal representation: " + octal);
}
}