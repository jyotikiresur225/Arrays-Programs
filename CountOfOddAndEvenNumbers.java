package Arrays;

import java.util.Scanner;

public class CountOfOddAndEvenNumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of the array");
		int size = sc.nextInt();
		System.out.println("enter the elements");
		int ar[] = new int[size];
		for (int i = 0; i < ar.length; i++) {
			ar[i] = sc.nextInt();
		}
		int os = 0;
		int es = 0;
		for (int i = 0; i < ar.length; i++) {
			if (ar[i] % 2 == 0) {
				es++;

			} else
				os++;  

		}
		System.out.println("odd count=" + os);

		System.out.println("even count=" + es);

		sc.close();
	}
}
