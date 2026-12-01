package Number_System;

public class single_non_repeating {
	 public static void main(String[] args)
	 {
		 int arr[]= {12,89,56,12,7,89,56,4,7};
		 int result = 0;
		 for(int i=0;i<arr.length;i++)
		 {
			 result = result^arr[i];
		 }
		 System.out.println("The non repeating number : " + result);
	 }
}
