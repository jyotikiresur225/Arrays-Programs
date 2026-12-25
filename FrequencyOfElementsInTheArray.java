package Arrays;

public class FrequencyOfElementsInTheArray {
  public static void main(String[] args) {
	  int[] arr=ArrayOperations.readArray();
		
		for(int i=0;i<arr.length;i++)  //for traversing the array
		{
			int count=1;
			for(int j=i+1;j<arr.length;j++)  //for comparing the array elements
			{
				if(arr[i]==arr[j])
				{
					
					count++;
					arr[j]=Integer.MIN_VALUE; //when the zero is dulpicated in the array input it prints zero when we give as Integer.MIN_VALUE
				}
			}
			if(arr[i]!=Integer.MIN_VALUE)
				System.out.println(arr[i]+" "+"count is:"+count);
			//System.out.println("count is:"+count);
		}
  }
}
  

