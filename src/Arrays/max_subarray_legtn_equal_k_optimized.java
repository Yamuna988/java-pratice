
//ONLY FOR +VE VALUES IN ARRAY IT WILL WORK
package Arrays;

public class max_subarray_legtn_equal_k_optimized {

	public static void main(String[] args) {

        int arr[] = {1, 4, 3, 2, 9, 8, 2, 8};

        int k = 10;
        int maxlen = 0;
        int sum = 0;
        int left = 0;
        for(int right = 0; right < arr.length; right++)
        {
        	sum =sum + arr[right];
        	while(sum > k)
        	{
        		sum = sum - arr[left];
        		left++;
        	}
        	if(sum == k)
        	{
        		maxlen = Math.max(maxlen, right-left+1);
        	}
        }
        System.out.println(maxlen);
}
}
