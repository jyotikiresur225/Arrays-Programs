package Arrays;

import java.util.Scanner;

public class AverageOfArray {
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
		int sum=0;
		for(int i=0;i<ar.length;i++)
		{
			sum=sum+ar[i];
			
		}
		float avg=(float)sum/size;
		System.out.println("average of array elements are="+avg);
		sc.close();
}
  }
