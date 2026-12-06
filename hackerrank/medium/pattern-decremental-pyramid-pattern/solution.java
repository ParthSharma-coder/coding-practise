import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++)
        {
            sum+=i;
        }
        for(int j=n;j>0;j--)
        {
            for(int k=0;k<j;k++)
            {
                System.out.print(sum);
                if(k<j-1)
                {
                    System.out.print("*");
                }
                sum-=1;
            }
            System.out.println();
        }
    }
}
