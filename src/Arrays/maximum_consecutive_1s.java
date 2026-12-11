package Arrays;

public class maximum_consecutive_1s {

	public static void main(String[] args) {

        int arr[] = {2, 5, 1, 1, 9, 8, -2, -8, 1, 1, 1, 1, 3, 0};
        int count = 0;
        int max = 0;
        {
        	for(int i = 0; i < arr.length; i++) 
        	{
        		if(arr[i] == 1)
        		{
        		count++;
        			max = Math.max(max,count);
        		}
        		else
        		{
        			count = 0;
        		}
        	}
        	System.out.println("Maximum consecutive 1's: " + max);
        }
}
}


//HERE CONSECUTIVE 1'S ARE COUNTED AND WRIITEN
//IF OTHER NUMBER APPEARS THEN IT STOPS 
//AGAIN IF 1'S ARE PRESENT CONSECUTIVLY IT WILL COUNT
//THE MAX CONSECUTIVE 1'S ARE PRINTED