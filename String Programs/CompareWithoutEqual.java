public class CompareWithoutEqual {
    @SuppressWarnings("StringEquality")
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "Hello";

        if (str1 == str2) {
            System.out.println("Both strings are the same (using ==).");
        } else {
            System.out.println("Both strings are different (using ==).");
        }

        if (str1.equals(str2)) {
            System.out.println("Both strings are the same (using equals()).");
        } else {
            System.out.println("Both strings are different (using equals()).");
        }
    }
}
