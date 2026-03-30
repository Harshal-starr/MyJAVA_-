public class Palindrome {
    public static void main(String[] args) {
        String name = "Helleh";
        name = name.toLowerCase();
        String pal = "";
        for(int i = name.length() - 1; i >= 0; i--){
            pal = pal + name.charAt(i);
        }

        if(pal.equals(name)){
            System.out.println("Your String is a palindrome.");
        }
        else{
            System.out.println("Your String is not a palindrome.");
        }
    }
}
