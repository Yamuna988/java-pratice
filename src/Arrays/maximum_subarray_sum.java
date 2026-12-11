package Arrays;

public class maximum_subarray_sum {


    public static void main(String[] args) {

        int arr[] = {1, 4, -3, 2, 9, 8, -2, -8};

  
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) 
        {
            int sum = 0;
        	for(int j = i;j < arr.length; j++)
        	{
        		sum = sum + arr[j];
        		max = Math.max(max, sum);
        	}
        	
        }
        System.out.print("Maximum subarray sum =  " + max);
}
}