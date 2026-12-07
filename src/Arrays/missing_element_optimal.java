package Arrays;

public class missing_element_optimal {
	 public static void main(String[] args) {

	        int arr[] = {1,3,4,5};
	        int n = 5;
	        int sum = n*(n+1)/2;
	        int sum2 = 0;
	        for(int i = 0; i < arr.length; i++)
	        {
	            sum2 = sum2 + arr[i];
	   
	        }
	        int missing = sum - sum2;
	        System.out.println("missing element is: "+missing);
}
}
