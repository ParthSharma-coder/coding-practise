import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        char d=sc.next().charAt(0);
        char c=Character.toLowerCase(d);
        if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u')
        {
            System.out.println("Vowel");
        }
        else
        {
            int a=(int)c;
            if((a>=65 && a<=90) || (a>=97 && a<=122))
            {
                System.out.println("Consonant");
            }
            else
            {
                System.out.println("Not an alphabet");
            }
        }
        
        
    }
}
