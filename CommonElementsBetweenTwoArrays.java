
package Arrays;

public class CommonElementsBetweenTwoArrays {

    public static void main(String[] args) {

        int[] arr = ArrayOperations.readArray();
        int[] brr = ArrayOperations.readArray();

        System.out.println("Common elements are:");

        for (int i = 0; i < arr.length; i++) {

            int count = 0;

            // Check whether the element appeared earlier in the first array
            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    count++;
                    break;
                }
            }

            if (count == 0) {
                for (int j = 0; j < brr.length; j++) {

                    if (arr[i] == brr[j]) {
                        System.out.print(arr[i] + " ");
                        break;
                    }
                }
            }
        }
    }
}
