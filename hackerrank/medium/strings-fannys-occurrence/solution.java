import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String s=sc.nextLine();
        char c=sc.next().charAt(0);
        String k="";
        for(int i=0;i<s.length();i++)
        {
            char j=s.charAt(i);
            if(j==c)
            {
                continue;
            }
            k=k+j;
        }
        System.out.println(k);
    }
}
