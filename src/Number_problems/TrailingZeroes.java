package Number_problems;
import java.util.Scanner;
public class TrailingZeroes {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();
	        int fact=1;
	        for(int i=1;i<=num;i++)
	        {
	        	fact = fact*i;
	        }
	        int count = 0;
	        while(fact%10==0)
	        {
	        	count++;
	        	fact = fact/10;
	        }
	        System.out.println(count);
}
}



//TAKE ONE NUMBER AND DO FACTORIAL OF THAT NUMBER
//IN FACTORIAL HOW MANY ZEROES ARE THERE THAT IS THE ANSWER