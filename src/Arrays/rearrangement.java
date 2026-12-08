package Arrays;

public class rearrangement {

	 public static void main(String[] args) {

	        int arr[] = {1, -9, -8, 2, 9, -47};
	        int result[] = new int[arr.length];
	        int positive = 0;
	        int negative = 1;
	        for (int i = 0; i < arr.length; i++) 
	        {
	        	if(arr[i] < 0)
	        	{
	        		result[negative] = arr[i];
	        		negative = negative+2;
	        	}
	        	else
	        	{
	        		result[positive] = arr[i];
	        		positive = positive + 2;
	        	}
	        	
	        }
	        for (int i = 0; i < result.length; i++) 
        	{
        	    System.out.print(result[i] + " ");
        	}
}
}


//PRINT POSTIVE ELEMENTS = EVEN POSITION
//NEGATIVE ELEMENTS = ODD POSITION