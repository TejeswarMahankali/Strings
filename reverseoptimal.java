import java.util.*;

class Main {
    public void m2() {
        String st = "kuk";

        StringBuilder s = new StringBuilder(st);
        s.reverse();

        if (st.equals(s.toString())) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }

    public static void main(String[] args) {
        Main m = new Main();
        m.m2();
    }
}