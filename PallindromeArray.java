package Arrays;

public class PallindromeArray {
	public static void main(String[] args) {
		int arr[] = ArrayOperations.readArray();
		int i = 0;
		int j = arr.length - 1;
		boolean flag = false;

		while (i < j) {
			if (arr[i] == arr[j]) {
				i++;
				j--;
			} else {
				flag = true;
				break;

			}
		}
		if (flag == true)

			System.out.println("it is not a pallindrome array");
		else
			System.out.println("it is a pallindrome array");

	}
}
