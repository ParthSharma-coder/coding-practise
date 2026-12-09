import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        int n=sc.nextInt();
        char c=sc.next().charAt(0);
        int count=0;
        for(int i=0;i<n;i++)
        {
            char j=s.charAt(i);
            if(j==c)
            {
                count+=1;
            }
        }
        System.out.println(count);
    }
}
