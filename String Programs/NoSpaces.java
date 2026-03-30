public class NoSpaces {
    public static void main(String[] args) {
        String name = "   Harshal More   ";
        System.out.println("Before: [" + name + "]");
        System.out.println("After: [" + name.trim() + "]");

        String Newname = name.replaceAll("\\s", "");
        System.out.println("\nNot spaces in between the string: " + Newname);
    }
}
