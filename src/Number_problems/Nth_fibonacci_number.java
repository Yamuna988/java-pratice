package Number_problems;

import java.util.Scanner;

public class Nth_fibonacci_number {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of n: ");
        int n = sc.nextInt();
        int a =0;
        int b=1;
        if(n<=0)
        {
        	System.out.println("Invalid position");
        }
        if(n==1)
        {
        	System.out.println(a);
        }
        if(n==2)
        {
        	System.out.println(b);
        }
        for(int i=3;i<=n;i++)
        {
        	int c= a + b;
        	a=b;
        	b=c;
        }
        System.out.println("Nth term : "+b);
}
}