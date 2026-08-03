// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class Main {
    public void m2()
    {
        char c = 't';
        c=Character.toUpperCase(c);
        if(c=='A'||c=='E'||c=='I'||c=='O'||c=='U')
        {
            System.out.println("Vowel");
        }
        else
        {
            System.out.println("consonant");
        }
    }
    public static void main(String[] args) {
        //System.out.println("Start small. Ship something.");
        Main m = new Main();
        m.m2();
    }
}