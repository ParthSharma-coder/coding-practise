import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s= sc.nextLine();
        int n=sc.nextInt();
        String a="";
        int count=0;
        for(int i=0;i<n;i++)
        {
            char c=s.charAt(i);
            if(Character.isLowerCase(c))
            {
                a=a+c;
                count=count+1;
            }
        }
        System.out.println(a+" "+count);
    }
}
