
// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;

class Main {
    public void m1() {
        String s = "teja";
        int length = 0;
        for (char t : s.toCharArray()) {
            length++;
        }
        System.out.println(length);
    }

    public static void main(String[] args) {
        // System.out.println("Start small. Ship something.");
        Main m = new Main();
        m.m1();
    }
}