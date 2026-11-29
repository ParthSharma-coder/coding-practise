import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n%4==0)
        {
            if(n%100==0)
            {
                if(n%400==0)
                {
                     System.out.println("Schedule Event");
                }    
                else
                {
                    System.out.println("No Event This Year");
                }
            }
               
            else
            {
                System.out.println("Schedule Event");
            }
        }
        else{
            System.out.println("No Event This Year");
        }
    }
}
