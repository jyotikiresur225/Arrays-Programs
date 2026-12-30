package Arrays;

public class MissingElementsInTheArray {
  public static void main(String[] args) {
	int[] arr=ArrayOperations.readArray();
	
	for(int i=0;i<arr.length-1;i++)
	{
		int f=arr[i];
		int l=arr[i+1];
		
		for(int j=f+1;j<l;j++)
			System.out.print(j+" ");
		
	}
}
}
