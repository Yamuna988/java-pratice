package Patterns;

public class pattern4 {
	public static void main(String[] args)
	   {
	   int n = 7;
	   for(int i = 1; i <= n*2-1; i++)
	   {
		   for (int j = 1; j <= n*2; j++)
		   {
			   if(i+j<=n+1  && i>=j)
			   {
				   System.out.print("*");
			   }
			   else
			   {
				   System.out.print(" ");
			   }
				   
		   }
		   System.out.println();
}
	   }
}