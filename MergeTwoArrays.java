package Arrays;

public class MergeTwoArrays {
   public static void main(String[] args) {
	int[] arr=ArrayOperations.readArray();
	int[] brr=ArrayOperations.readArray();
	
	int[] crr=new int[arr.length+brr.length];
	
	for(int i=0;i<crr.length;i++)
	{
		if(i<arr.length)
			crr[i]=arr[i];
		else
			crr[i]=brr[ i-arr.length];   //i=arr.length--this works for both equal size and unequal size of the arrays 
	}                                      //if we take i-brr.length we will not be able to merge unequal arrays
	ArrayOperations.displayArray(crr);
}
}

