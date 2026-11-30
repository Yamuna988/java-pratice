package Number_problems;

import java.util.Scanner;
public class Lcm {

	    public static void main(String[] args) {
	    	Scanner sc = new Scanner(System.in);
	        System.out.print("Enter 1st number: ");
	        int a = sc.nextInt();
	        System.out.print("Enter 2nd number: ");
	        int b = sc.nextInt();
	        
	        int max = (a>b)?a:b;
	        
	        while(true)
	        {
	        if(max%a == 0 && max%b == 0)
	        {
	        	System.out.println("LCM : "+ max);
	        	break;
	        }
	        max++;
	        }
	}
	}
