package Arrays;

import java.util.Scanner;

public class LinearSearch {
  public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int[] arr=ArrayOperations.readArray();
	
	System.out.println("enter the element to be found in the array");
	int ele=sc.nextInt();
	
	boolean flag=false;
	for(int i=0;i<arr.length;i++)
	{
		if(ele==arr[i])
		{
			flag=true;
			System.out.println("element found at index:"+i);
			break;
		}
	}
	if(flag==false)
		System.out.println("element not found ");
}
}
