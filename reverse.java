
// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;

class Main {
    public void m2()
    {
        String st = "kuk";
        StringBuilder s = new StringBuilder();
        char z[]=st.toCharArray();
        for(int i=0;i<z.length;i++)
        {
            s.append(z[i]);
        }
        s.reverse();
        System.out.println(s.toString());
    }
    public static void main(String[] args) {
        //System.out.println("Start small. Ship something.");
        Main m = new Main();
        m.m2();
    }
}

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