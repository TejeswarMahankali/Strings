
// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;

class Main {
    public void m2() {
        String st = "kuk";
        char c[] = st.toCharArray();
        String s = "";
        for (int i = c.length - 1; i >= 0; i--) {
            s = s + c[i];
        }
        if (s.equals(st)) {
            System.out.println("palindrome");
        }
    }

    public static void main(String[] args) {
        // System.out.println("Start small. Ship something.");
        Main m = new Main();
        m.m2();
    }
}