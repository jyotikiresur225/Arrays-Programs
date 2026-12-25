package Arrays;

public class InsertionSort {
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
  }
}
