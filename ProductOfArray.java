package Arrays;

import java.util.Scanner;

public class ProductOfArray {
   public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of the array");
		int size=sc.nextInt();
		System.out.println("enter the elements");
		int ar[]=new int[size];
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=sc.nextInt();
		}
		int product=1;
		for(int i=0;i<ar.length;i++)
		{
			product=product*ar[i];
		}
		System.out.println("product of array elements are="+product);
		sc.close();
}
}
