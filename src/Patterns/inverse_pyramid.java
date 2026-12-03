package Patterns;

public class inverse_pyramid {
	 public static void main(String[] args) {

		   
	        int n = 5;
	        int space = 0;
	        int star = n*2-1;
	        for(int i=1; i <= n; i++)
	        {
	        	//space
	        	for(int j=1; j <= space; j++)
	        	{
	        		System.out.print(" ");
	        		
	        	}
	        	//star
	        	for(int k=1; k <= star; k++)
	        	{
	        		System.out.print("*");
	        	}
	        	
	        	space++;
     		star= star - 2;
	        	System.out.println();
	        }
}
}
