public class NumPalindrome {
    public static void main(String[] args) {
        int number = 12345;
        int reverse = 0;
        int remainder;

        while(number != 0)
        {
            remainder = number%10;
            reverse = reverse * 10 + remainder;
            number /= 10;
        }
        System.out.println("Reversed number is " + reverse);
    }
}
