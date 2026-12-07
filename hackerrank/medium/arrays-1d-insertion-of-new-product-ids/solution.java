import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int []arr= new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        int j=0;
        for(int i=0;i<n;i++)
        {
            if(arr[i]<k)
            {
               System.out.print(arr[j]+" ");
            }
            else
            {
                System.out.print(k+" ");
                break;
            }
            j++;
        }
        int t=j;
        for(int i=t;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}
