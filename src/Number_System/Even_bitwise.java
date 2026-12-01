package Number_System;
import java.util.Scanner;


public class Even_bitwise {
	  public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();
	        if((num&1)==0)
	        {
	        	System.out.println("Even");
	        }
	        else
	        {
	        	System.out.println("Odd");
	        }

}
}


//WE NEED TO PERFORM & OPERATION BETWEEN NUMBER AND 1
//IF IT IS 0 THEN EVEN