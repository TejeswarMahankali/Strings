// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class Main {
    public void m1()
    {
        char c = '0';
        if(((c>='a')&&c<='z')||((c>='A')&&c<='Z'))
        {
            System.out.println("alphabet");
        }
    }
    public static void main(String[] args) {
       //System.out.println("Start small. Ship something.");
       Main m = new Main();
       m.m1();
       
    }
}