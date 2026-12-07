package Arrays;

public class missing_element {
	 public static void main(String[] args) {

	        int arr[] = {1,3,4,5};
	        int n = 5;
	        int XOR1 = 0;
	        int XOR2 = 0;
	        for(int i = 1; i <= n; i++)
	        {
	            XOR1 = XOR1 ^ i;
	   
	        }
	        for(int i = 0; i < arr.length; i++)
	        {
	        	XOR2 = XOR2 ^ arr[i];
	        }
	        int missing = XOR1 ^ XOR2;
	        System.out.println("missing element is: "+missing);
}
}
