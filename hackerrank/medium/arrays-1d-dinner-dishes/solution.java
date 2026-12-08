import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int []arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
       
        int t;
        for(int i=0;i<n-1;i++)
        {
            int swap=0;
            for(int j=0;j<n-1-i;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    t=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=t;
                    swap=1;
                }
            }
            if(swap==0)
            {
                break;
            }
        }
        if(arr.length<1)
        {
            System.out.println(arr[0]);
        }
        else
        {
            System.out.println(arr[n-1]+arr[n-2]);
        }
    }
}
