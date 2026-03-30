public class Fabnacci{
    public static void main(String[] args){
        int number = 10;
        int firstnum = 0;
        int secondnum = 1;
        int nextnumber;

        for(int i = 0; i <= number; i++){
            System.out.println(firstnum + " + " + secondnum + " = ");
            nextnumber = firstnum + secondnum;
            firstnum = secondnum;
            secondnum = nextnumber;
            System.out.println("Answer: " + nextnumber);
        }
    }
}
