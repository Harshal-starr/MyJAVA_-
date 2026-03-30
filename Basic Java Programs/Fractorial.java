public class Fractorial {
    public static void main(String[] args) {
        double fact = 1;
        int number = 10;
        for (int i = 1; i <= number; i++) {
            fact = fact * i;
                System.out.println("the factorial of " + i + " is: " + fact);
        }
        }
    }

