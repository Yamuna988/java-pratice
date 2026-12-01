package Number_System;
import java.util.Scanner;

public class decimal_binary {
	public static void main(String[] args) {

	    Scanner sc = new Scanner(System.in);

	    System.out.print("Enter a deciamal number: ");
	    int num = sc.nextInt();
	    String binary =" ";
	    int temp =num;
	    while(temp>0)
	    {
	    	int rem = temp % 2;
	    	binary = rem +binary;
	    	temp = temp/2;
	    }
	    System.out.println("Binary representation: " + binary);
}
}
