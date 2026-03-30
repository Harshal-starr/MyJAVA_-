public class LengthWithoutlength {
    public static void main(String[] args) {
        String str = "Hello, World!";
        int count = 0;

        // Iterate through the string until we reach the end
        while (true) {
            try {
                str.charAt(count);
                count++;
            } catch (IndexOutOfBoundsException e) {
                break; // Exit the loop when we go out of bounds
            }
        }

        System.out.println("Length of the string is: " + count);
    }
}
