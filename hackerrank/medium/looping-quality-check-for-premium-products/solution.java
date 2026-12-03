import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int count =0;
        for(int i=1;i<n;i++)
        {
            if((n%i)==0)
            {
                count+=1;
            }
        }
        if(count==1)
        {
            System.out.println("Premium Product");
        }
        else 
        {
            System.out.println("Regular Product");
        }
    }
}
