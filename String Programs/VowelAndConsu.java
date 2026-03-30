public class VowelAndConsu {
    public static void main(String[] args){
        String name = "Harshal";
        name = name.toLowerCase();
        int count = 0;

        for(int i = 0; i < name.length(); i++){
            if(name.charAt(i) == 'a' || name.charAt(i) == 'e' || name.charAt(i) == 'i' || name.charAt(i) == 'o' || name.charAt(i) == 'u'){
                count++;
            }
        }
        
        int anti = name.length();
        anti = anti - count;
        System.out.println("Number of Vowels: " + count);
        System.out.print("Number of Consonents: " + anti);
    }
}
