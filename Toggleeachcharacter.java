
// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;

class Main {
    public void m2() {
        String s = "pRepInsta";
        char c[] = s.toCharArray();
        String st = "";
        for (int i = 0; i < c.length; i++) {
            if (i % 2 == 0) {
                st = st + Character.toLowerCase(c[i]);
            } else {
                st = st + Character.toUpperCase(c[i]);
            }
        }
        System.out.println(st);
    }

    public static void main(String[] args) {
        Main m = new Main();
        m.m2();

    }
}