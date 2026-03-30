public class Reverse{
    public static void main(String[] args){
        String name = "Hello";
        StringBuilder rev = new StringBuilder();
        rev.append(name);
        rev.reverse();
        System.out.println(rev);
    }
}