import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n=sc.nextInt();
       int i=n;
       while(i>1)
       {
        System.out.print(i+" ");
        if(i%2==0)
        {
            i=i/2;
        }
        else
        {
            i=(i*3)+1;
        }
        
       }
       System.out.print("1");
    }
}
