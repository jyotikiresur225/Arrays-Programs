package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class LeftRotationByNPositions {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] arr = ArrayOperations.readArray();

        System.out.println("enter the number of rotations");
        int n = sc.nextInt();

        int rotations = n % arr.length;
        int i = 1;

        while (rotations > 0) {
            int temp = arr[0];
            int j = 1;

            while (j < arr.length) {
                arr[j - 1] = arr[j];
                j++;
            }

            arr[arr.length - 1] = temp;

            rotations--;

            System.out.println(Arrays.toString(arr) + " " + (i++));
            System.out.println("--------------------");
        }

        ArrayOperations.displayArray(arr);
    }
}