public class Prime{
    public static void main(String[] args){
    int number = 13;

    if(number%2 == 0 || number%3 == 0){
        System.out.println("Your number " + number + " is not a prime.");
    }
    else{
        System.out.println("Your number " + number + " is a prime.");
    }
}
}