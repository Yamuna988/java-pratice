package Arrays;

public class sorted {
public static boolean sorted(int arr[])
{
	for(int i =1; i < arr.length ; i++)
	{
		if(arr[i] >= arr[i-1])
		{
			continue;
		}
		else
		{
			return false;
		}
	}
	return true;
}
public static void main(String[] args)
{
	int arr[] = { 1,67,76,89,54,67 };
	boolean s = sorted(arr);
	if(s)
	{
		System.out.println("Sorted");
	}
	else
	{
		System.out.println("Not sorted");
	}
}
}
