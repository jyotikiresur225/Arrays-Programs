package Arrays;

import java.util.ArrayList;
import java.util.TreeSet;

public class NthLargestElementInTheArray {
   public static void main(String[] args) {
	int[] arr= {1,2,3,4,1,3,8,5,4,5,2,3};
	int n=4;
	TreeSet<Integer> ts=new TreeSet<>();
	for(int i=0;i<arr.length;i++)
		ts.add(arr[i]);
	System.out.println(ts);
	
	ArrayList<Integer> al=new ArrayList(ts);
	System.out.println(al.get(al.size()-n));
}
}
