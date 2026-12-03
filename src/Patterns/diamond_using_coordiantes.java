package Patterns;

public class diamond_using_coordiantes {
	public static void main(String[] args)
	   {
	   int n = 6;
	   for(int i = 1; i <= n*2-1; i++)
	   {
		   for (int j = 1; j <= n*2-1; j++)
		   {
			  if(i <= n)
			  {
				  if(i+j >= n+1 && j-i<=n-1)
				  {
					  System.out.print("*");
				  }
				  else
				  {
					  System.out.print(" ");
				  }
			  }
			  else
			  {
				  if(i-j <= n-1 && j+i <= n*3-1)
				  {
					  System.out.print("*");
				  }
				  else
				  {
					  System.out.print(" ");
				  }
			  }
			 
		   }
		   System.out.println();
	   }
	   
}
}

//IT WILL WORK WITHEVEN AND ODD NUMBER
