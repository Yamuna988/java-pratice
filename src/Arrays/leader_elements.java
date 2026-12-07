package Arrays;

public class leader_elements {
	public static void main(String[] args) {

        int arr[] = {1,9,29,4,3,7,1,2};
        int max = arr[arr.length - 1];

        System.out.print(max + " ");

        for(int i = arr.length - 2; i >= 0; i--) {

            if(arr[i] >= max) {

                System.out.print(arr[i] + " ");
                max = arr[i];

            }
        }
    }
}



//START FROM THE LAST ELEMENT
//LAST ELEMENT IS ALWAYS A LEADER
//TAKE A ELEMENT CHECK THE RIGHT SIDE ELEMENTS 
//IF ELEMENT > RIGHT SIDE ALL ELEMENTs -> LEADER
//IF ELEMENT < RIGHT SIDE ALL ELEMENT -> NOT A LEADER