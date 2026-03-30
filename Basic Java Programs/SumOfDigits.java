public class SumOfDigits {
    public static void main(String[] args) {
        int[] number = {6 , 7 , 6 , 9};
        int sum = 0;

        for(int i = 0; i < number.length; i++){
            sum += number[i];
        }
        System.out.println("Sum is " + sum);
    }
}
