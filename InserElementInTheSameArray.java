package Arrays;

import java.util.Scanner;

public class InserElementInTheSameArray {
	public static void main(String[] args) {
		// without creating another array
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of an Array");
		int size = sc.nextInt();
		int [] arr = new int[size];
		
		//Storing elements
		for(int i=0; i<arr.length-1;i++) {      
			arr[i] = sc.nextInt();
		} 
		System.out.println("Enter the index value");
		int index=sc.nextInt();
		
		System.out.println("Enter the element");
		int ele = sc.nextInt();
		
		if(index<0 || index>=arr.length) {
			System.out.println("Invalid Index");
		}
		else {
			int j=arr.length-2;
			while(j>=index) {
				arr[j+1] = arr[j];
				j--;
			}
			arr[index] = ele;
				ArrayOperations.displayArray(arr);
			}
		}
	}

