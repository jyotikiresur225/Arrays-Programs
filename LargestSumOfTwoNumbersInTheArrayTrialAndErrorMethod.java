package Arrays;

public class LargestSumOfTwoNumbersInTheArrayTrialAndErrorMethod {

    public static void main(String[] args) {

        int[] arr = ArrayOperations.readArray();

        int sum = arr[0] + arr[1];

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] + arr[j] > sum)
                    sum = arr[i] + arr[j];
            }
        }

        System.out.println("Sum of the two largest elements in the array: " + sum);
    }
}