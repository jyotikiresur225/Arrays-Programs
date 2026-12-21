package Arrays;

import java.util.Scanner;

public class BinarySearch {
  public static void main(String[] args) {
	int[] arr=ArrayOperations.readArray();
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the element to be found in the array");
	int ele=sc.nextInt();
	int s=0;
	int e=arr.length-1;
	boolean flag=false;
	
	while(s<=e)
	{
		int mid=(s+e)/2;
		if(ele==arr[mid])
		{
			flag=true;
			System.out.println("element found at index:"+mid);
			break;
			
		}
		else if(ele>arr[mid])
		s=mid+1;
		else if(ele<arr[mid])
			e=mid-1;
	}
	if(flag==false)
		System.out.println("element not found");
	sc.close(); 
}
}
