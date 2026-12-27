package Arrays;

public class LeftRotatedArrayByOnePosition {
 public static void main(String[] args) {
	 int[] arr=ArrayOperations.readArray();
		
		int temp=arr[0];
		int j=1;
		
		while(j<arr.length)
		{
			arr[j-1]=arr[j];
			j++;
		}
		arr[arr.length-1]=temp;
		ArrayOperations.displayArray(arr);
}
}
