package Arrays;

public class FirstMinimumNumber {
  public static void main(String[] args) {
	  int arr[] = ArrayOperations.readArray();
		int fmin = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < fmin) {
				fmin = arr[i];
			}

		}
		System.out.println("first minimum element in the array is:" + fmin);
}
}
