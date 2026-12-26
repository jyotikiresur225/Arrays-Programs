package Arrays;

public class LargestSumOfTwoNumbersInTheArray {
	public static void main(String[] args) {
		int[] arr=ArrayOperations.readArray();
		isInsertionSort(arr);
	}
	  public static void isInsertionSort(int[] arr)
	  {
		  for(int i=1;i<arr.length;i++)
		  {
			  int temp=arr[i];
			  int j=i-1;
			  while(j>=0 && arr[j]>temp) // to avoid indexoutofboundexception
			  {
				  arr[j+1]=arr[j];
				  j--; 
			  }
			  arr[j+1]=temp;
		  }            
	
		  ArrayOperations.displayArray(arr);
		  int sum=(arr[arr.length-2]+arr[arr.length-1]);
		  System.out.println("sum of largest elements in the array="+sum);
	  }
}