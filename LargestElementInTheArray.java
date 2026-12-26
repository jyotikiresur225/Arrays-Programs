package Arrays;

public class LargestElementInTheArray {
	public static void main(String[] args) {
		int arr[] = ArrayOperations.readArray();
		int flarge = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > flarge) {
				flarge = arr[i];
			}

		}
		System.out.println("largest element in the array is:" + flarge);

	}
}
