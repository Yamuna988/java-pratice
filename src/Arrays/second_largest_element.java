package Arrays;

public class second_largest_element {
    public static void main(String[] args) {

        int arr[] = {10, 25, 5, 45, 15};

        int largest = Integer.MIN_VALUE ;
        int second = Integer.MIN_VALUE;

        for(int i = 1; i < arr.length; i++) {

            if(arr[i] > largest) {
                second = largest;
                largest = arr[i]; 
            }
            else if(arr[i] < largest && arr[i] > second)
            {
            	second = arr[i];
            }
        }

        System.out.println("2nd Largest element: " + second);
    }
}


//FOR ONLY TO WORK WITH POSITIVE ELEMENTS WE CAN USE
//INT LARGEST = ARR[0];
//INT SECOND = -1;