package Arrays;

public class third_largest_element {
	  public static void main(String[] args) {

	        int arr[] = {10, 25, 5, 45, 15};

	        int largest = Integer.MIN_VALUE ;
	        int second = Integer.MIN_VALUE;
	        int third = Integer.MIN_VALUE;

	        for(int i = 1; i < arr.length; i++) {

	            if(arr[i] > largest) 
	            {
	            	third = second;
	                second = largest;
	                largest = arr[i]; 
	            }
	            else if(arr[i] < largest && arr[i] > second )
	            {
	            	third = second;
	            	second = arr[i];
	            	
	            }
	            else if(arr[i] < second && arr[i] > third)
	            {
	            	third = arr[i];
	            }
	        }

	        System.out.println("3rd Largest element: " + third);
	    }
	}


