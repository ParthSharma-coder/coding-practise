import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       String m=sc.next();
       if(m.equals("rock"))
       {
        System.out.println("Paper");
       }
       else if(m.equals("paper"))
       {
        System.out.println("Scissors");
       }
       else if(m.equals("scissors"))
       {
        System.out.println("Rock");
       }
    }
}
