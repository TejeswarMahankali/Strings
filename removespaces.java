public class RemoveSpaces {
    public static void main(String[] args) {
        String str = "Hello World Java Program";

        String result = str.replace(" ", "");

        System.out.println("Original String: " + str);
        System.out.println("After Removing Spaces: " + result);
    }
}