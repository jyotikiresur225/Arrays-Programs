package Arrays;

import java.util.Scanner;

public class RemoveAnElementAtIndex {
	public static void main(String[] args) {
		// without creating another array
		Scanner sc = new Scanner(System.in);
		int[] arr = ArrayOperations.readArray();
		System.out.println("enter the index");
		int index = sc.nextInt();

		// storing the array element
		
		if (index < 0 || index >= arr.length)
			System.out.println("invalid index");
		else {
			int j = index + 1;
			while (j < arr.length) {
				arr[j - 1] = arr[j];
				j++;
			}
			arr[arr.length - 1] = 0;
			for (int i = 0; i < arr.length - 1; i++) {
				System.out.print(arr[i] + " ");
			}
		}
	}

}
