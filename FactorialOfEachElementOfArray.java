package Arrays;

public class FactorialOfEachElementOfArray {

    public static void main(String[] args) {

        int arr[] = ArrayOperations.readArray();

        for (int i = 0; i < arr.length; i++) {
            int fact = 1;

            for (int j = 1; j <= arr[i]; j++) {
                fact = fact * j;
            }

            arr[i] = fact;
        }

        ArrayOperations.displayArray(arr);
    }
}