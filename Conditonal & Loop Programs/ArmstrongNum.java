public class ArmstrongNum {
    public static void main(String[] args){
        int number = 153;
        int temp;
        int remainder;
        int result = 0;

        temp = number;

        while(temp != 0){
            remainder = temp%10;
            result += Math.pow(remainder, 3);
            temp /= 10;
        }

        if(result == number){
            System.out.println("number " + number + " is a armstrong number");
        }
        else{
            System.out.print("number " + number + " is not a armstrong number");
        }
    }
}
