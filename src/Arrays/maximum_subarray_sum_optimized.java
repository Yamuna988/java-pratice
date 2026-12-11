package Arrays;

//KADANE'S ALGORITHM 
public class maximum_subarray_sum_optimized {

	 public static void main(String[] args) {

	        int arr[] = {1, 4, -3, 2, 9, 8, -2, -8};
	        int max = Integer.MIN_VALUE;
	        int sum = 0;
	        for (int i=0; i < arr.length; i++)
	        {
	        	sum = sum + arr[i];
	        	if(sum > max)
	        	{
	        		max = sum;
	        	}
	        	if (sum < 0)
	        	{
	        		sum = 0;
	        	}
	        }
	        System.out.println("Maximum subarray sum = "+ max);

	  
}
}


