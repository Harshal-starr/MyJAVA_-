public class LargestLargest {
    public static void main(String[] args){
        int number1 = 10;
        int number2 = 20;
        int number3 = 30;

        if(number1 > number2 & number1 > number3){
            System.out.println("Number 1 is the largest");
        }
        else if(number2 > number1 & number2 > number3){
            System.out.println("Number 2 is the largest");
        }
        else if(number3 > number2 & number3 > number1){
            System.out.println("Number 3 is the largest");
        }
        else{
            System.out.println("Two or three numbers are same");
        }
    }
}
