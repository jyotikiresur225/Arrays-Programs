package Arrays;

public class MedianOfTwoSortedArray {
 public static void main(String[] args) {
	int[] arr=ArrayOperations.readArray();
	int[] brr=ArrayOperations.readArray();
	isMedian(arr,brr);
}
 public static void isMedian(int[] arr,int[] brr)
 {
	 
	 int[] crr=new int[arr.length+brr.length];
	 int i=0; // for arr
	 int j=0; //for brr
	 int k=0; //for crr
	 
	 while(k<crr.length)
	 {
		 if(i<arr.length && j<brr.length)
		 {
			 if(arr[i]<brr[j])
				 crr[k++]=arr[i++];
			 else
				 crr[k++]=brr[j++];
		 }
		 else if(i<arr.length)
			 crr[k++]=arr[i++];
		 else if(j<brr.length)
			 crr[k++]=brr[j++];
		 
	 }
	 ArrayOperations.displayArray(crr);
	 if(crr.length%2!=0) {
	 double median=crr[crr.length/2];
	 System.out.println("median= "+median);
	 //return median;
	 }
	 else
	 {
		 double median=(double)(crr[crr.length/2]+crr[(crr.length/2)-1])/2;
		 System.out.println("Median="+median);
		// return median;
	 }
 }
}
