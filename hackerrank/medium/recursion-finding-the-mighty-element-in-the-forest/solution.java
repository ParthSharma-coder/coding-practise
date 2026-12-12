import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {
    
    static int largest(int n, int a[]) {
        
        if (n == 0) {
            return a[0];
        }
        
        
        int maxOfRest = largest(n - 1, a);
       
        if (a[n] > maxOfRest) {
            return a[n];
        } else {
            return maxOfRest;
        }
    }

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n=sc.nextInt();
       int []a = new int[n];
       for(int i=0;i<n;i++)
       {
          a[i]=sc.nextInt();
       }
  
       System.out.println(largest(n-1,a));
    }

}
