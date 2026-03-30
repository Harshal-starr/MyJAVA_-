public class SumOfArray {
    public static void main(String[] args) {
        int[] arr = {10, 25, 3, 4, 59};
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        System.out.println("The sum of the array elements is: " + sum);
    }
}
