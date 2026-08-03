
// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;

class Main {
    public void m2() {
        String st = "Muqsith";
        st = st.toUpperCase();
        char c[] = st.toCharArray();
        String s = "";
        for (int i = 0; i < c.length; i++) {
            if (c[i] != 'A' && c[i] != 'E' && c[i] != 'I' && c[i] != 'O' && c[i] != 'U') {
                s = s + c[i];
            }
        }
        System.out.println(s);
    }

    public static void main(String[] args) {
        // System.out.println("Start small. Ship something.");
        Main m = new Main();
        m.m2();
    }
}