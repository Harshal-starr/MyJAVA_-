public class MergeTwoArray {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {4, 5, 6};

        int[] mergedArray = new int[arr1.length + arr2.length];

        // Copy elements from the first array
        System.arraycopy(arr1, 0, mergedArray, 0, arr1.length);

        // Copy elements from the second array
        System.arraycopy(arr2, 0, mergedArray, arr1.length, arr2.length);

        // Print the merged array
        System.out.print("Merged Array: ");
        for(int num : mergedArray) {
            System.out.print(num + " ");
        }
    }
}
