package Arrays;

public class SumOfTwoNumbersEqualToTargetElement {

    public static void main(String[] args) {

        int[] arr = ArrayOperations.readArray();
        int target = 40;

        int[] brr = isTwoSum(arr, target);

        if (brr[0] != -1)
            System.out.println(brr[0] + "," + brr[1]);
        else
            System.out.println("No pair found");
    }

    public static int[] isTwoSum(int[] arr, int target) {

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] + arr[j] == target) {
                    return new int[] {i, j};
                }
            }
        }

        return new int[] {-1, -1};
    }
}