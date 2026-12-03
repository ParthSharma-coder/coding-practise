import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int o;
        int i=n;
        while(true)
        {
            if(i%4==0)
            {
                if(i%100==0)
                {
                    if(i%400==0)
                    {
                        o=i;
                        System.out.println(o);
                        break;
                    }
                    
                }
                else
                {
                    o=i;
                    System.out.println(o);
                    break;
                }
            }
            i++;
        }
    }
}
