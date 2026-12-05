import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int p=n-1;
        for(int i=0;i<n;i++)
        {
            for(int j=p;j>0;j--)
            {
                System.out.print("  ");
            }
            for(int k=0;k<i+1;k++)
            {
                System.out.print("* ");
            }
            System.out.println();
            p=p-1;
        }
    }
}
