import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
      Scanner sc =new Scanner(System.in);
      int n=sc.nextInt();
      int p=0;
      for(int i=n;i>0;i--)
      {
        for(int j=0;j<p;j++)
        {
            System.out.print("  ");
        }
        for(int k=n;k>p;k--)
        {
            System.out.print("* ");
        }
        p=p+1;
        System.out.println();
      }
    }
}
