package Arrays;

public class ThirdMaximumNumber {
   public static void main(String[] args) {
	   int arr[]=ArrayOperations.readArray();
		int flarge=arr[0];
		//int slarge=0;   // 5 5 4 3 2
		int slarge=	Integer.MIN_VALUE;  //negative value 
		int tlarge=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>flarge)
			{
				tlarge=slarge;
				slarge=flarge;
				flarge=arr[i];
			}
			else if(arr[i]>slarge && arr[i]!=flarge )  //unsorted and duplicates
				slarge=arr[i];
		}
		System.out.println("third largest element is:"+tlarge);
}
}
