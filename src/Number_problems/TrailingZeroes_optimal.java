package Number_problems;

import java.util.Scanner;

public class TrailingZeroes_optimal {
public static int trailing(int num)
{
	int result = 0;
	int powerOf5=5;
	while(num>=powerOf5)
	{
	result = result + num/powerOf5;
	powerOf5 = powerOf5 * 5;
	}
	return result;
}
public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a number: ");
    int num = sc.nextInt();
    System.out.println(trailing(num));
}
}