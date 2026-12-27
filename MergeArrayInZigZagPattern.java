package Arrays;
// this code works for both equal and unequal arrays because of is condition
public class MergeArrayInZigZagPattern {
  public static void main(String[] args) {
	  int[] arr=ArrayOperations.readArray();
		int[] brr=ArrayOperations.readArray();
		
		int[] crr=new int[arr.length+brr.length];
		
		int i=0;//arr
		int j=0;//brr
		int k=0;//crr
		
		while(k<crr.length)
		{
			if(i<arr.length)
				crr[k++]=arr[i++];
			
			if(j<brr.length)
				crr[k++]=brr[j++];
		}
		ArrayOperations.displayArray(crr);
}
}
