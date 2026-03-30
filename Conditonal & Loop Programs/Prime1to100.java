public class Prime1to100 {
    public static void main(String[] args){
        int number = 100;
        
        for(int i = 1; i <= number; i++){
            if(i == 2 || i == 3){
                System.out.println("Your number " + i + " is a prime");
            }
            else if(i%2 == 0 || i%3 == 0){
                System.out.println("Your number " + i + " is not a prime.");
            }
            else{
                System.out.println("Your number " + i + " is a prime.");
            }
        }
    }
}
