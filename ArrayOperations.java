package Arrays;

import java.util.Scanner;

public class ArrayOperations {
    public static int[] readArray()  {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of the array");
		int size = sc.nextInt();
		int[] ar = new int[size];
		
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=sc.nextInt();
		}
		//System.out.println(ar);
		return ar;
		
	}
    
    public static void displayArray(int ar[])
    {
    	for(int i=0;i<ar.length;i++)
    	{
    		System.out.print(ar[i]+" ");
    	}
    }
}
