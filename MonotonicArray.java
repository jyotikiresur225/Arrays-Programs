package Arrays;

public class MonotonicArray {
  public static void main(String[] args) {
	int[] arr=ArrayOperations.readArray();
	
	boolean increasing=false;
	boolean decreasing=false;
	
	for(int i=1;i<arr.length;i++)
	{
		if(arr[i]>arr[i-1])
			increasing=true;
		else if(arr[i]<arr[i-1])
		decreasing=true;
	}
	if(increasing==false||decreasing==false)
		System.out.println("it is a monotonic array");
	else
		System.out.println("it is not a monotonic array");
}
}
