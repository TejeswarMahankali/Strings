
//Capitalize the First and Last letter of Each Word of a String
import java.util.*;

class S18 {
    public void m(String st) {
        String s[] = st.split(" ");
        String f = "";
        for (int i = 0; i < s.length; i++) {
            f = f + te(s[i]);
            if (i < s.length - 1) {
                f = f + " ";
            }
        }
        System.out.println(f);
    }

    public String te(String t) {
        String pf = "";
        char c[] = t.toCharArray();
        for (int i = 0; i < c.length; i++) {
            char z = c[i];
            if (i == 0) {
                pf = pf + Character.toUpperCase(z);
            } else if (i == c.length - 1) {
                pf = pf + Character.toUpperCase(z);
            } else {
                pf = pf + z;
            }
        }
        return pf;

    }

    public static void main(String args[]) {
        String st = "prep inst is best";

        S18 o = new S18();
        o.m(st);
    }
}