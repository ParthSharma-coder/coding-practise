import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int l=0;
        for(int i=0;i<n*2;i=i+2)
        {
            for(int j=n-1;j>l;j--)
            {
                System.out.print("  ");
            }
            l=l+1;
            for(int k=0;k<i+1;k++)
            {
                System.out.print("* ");
            }
            System.out.println();
            
        }
       
        
    }
}
