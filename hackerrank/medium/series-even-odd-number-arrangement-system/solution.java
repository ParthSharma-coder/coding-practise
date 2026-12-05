import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n=sc.nextInt();
       int j=1;
       int i=2;
       while(i<=n+1 && j<=n+1)
       {
        if(i%2==0)
        {
            System.out.print(i+" ");
            i=i+2;
        }
         System.out.print(j+" ");
         j=j+2;
       }
    }
}
