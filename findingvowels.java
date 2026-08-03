
// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;

class Main {
    public void m2() {
        String st = "Muqsith";
        st = st.toUpperCase();
        char c[] = st.toCharArray();
        int length = 0;
        for (int i = 0; i < c.length; i++) {
            if (c[i] == 'A' || c[i] == 'E' || c[i] == 'I' || c[i] == 'O' || c[i] == 'U') {
                length++;
            }
        }
        System.out.println(length);
    }

    public static void main(String[] args) {
        Main m = new Main();
        m.m2();

    }
}