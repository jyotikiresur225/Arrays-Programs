package Arrays;

import java.util.Arrays;

public class BubbleSort {
	public static void main(String[] args) {
		int[] arr = ArrayOperations.readArray();
		isBubbleSort(arr);

	}

	public static void isBubbleSort(int[] arr) {
		for (int i = 0; i < arr.length - 1; i++) // this for is for number of passes
		{
			boolean flag = false;
			for (int j = 0; j < arr.length - 1 - i; j++) { // this for is for number of times comparing the elements of
															// the array
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j + 1]; // These three lines are responsible for swapping
					arr[j + 1] = arr[j];
					arr[j] = temp;
					flag = true;
				}
				System.out.println(Arrays.toString(arr));

			}
			// System.out.println(Arrays.toString(arr));
			System.out.println("-------------------------------------------");
			if (flag  ==false)
				break;
		}
		ArrayOperations.displayArray(arr);
	}
}
