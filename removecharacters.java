import java.util.*;

class Main {
    public static void main(String[] args) {
        String str = "Teja@123 Team!";

        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if ((ch >= 'A' && ch <= 'Z') || 
                (ch >= 'a' && ch <= 'z')) {
                result = result + ch;
            }
        }

        System.out.println(result);
    }
}