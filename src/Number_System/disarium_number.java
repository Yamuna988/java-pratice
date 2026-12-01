package Number_System;

import java.util.Scanner;

public class disarium_number {
	public static void main(String[] args) {

	    Scanner sc = new Scanner(System.in);

	    System.out.print("Enter a number: ");
	    int num = sc.nextInt();
	    int temp=num;
	    int count = 0;
	    while(temp>0)
	    {
	    	count++;
	    	temp = temp/10;
	    }
	    temp=num;
	    int sum =0;
	    while(temp>0)
	    {
	    	int rem = temp%10;
	    	int power = 1;
	    	for(int i=1;i<=count;i++)
	    	{
	    		power = power*rem;
	    	}
	    	sum=sum+power;
	    	count--;
	    	temp=temp/10;
	    }
	    if(num==sum)
	    {
	    	System.out.println("The number is Disarium");
	    }
	    else
	    {
	    	System.out.println("The number is not a Disarium");
	    }
}
}

//THE SUM OF DIGITS RAISED TO THEIR RESPECTIVITY POSITION = ORIGINAL NUMBER
//135 = 1^1+3^2+5^3 =1+9+125 =135
