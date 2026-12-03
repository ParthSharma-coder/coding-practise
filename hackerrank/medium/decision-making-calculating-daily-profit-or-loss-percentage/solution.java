import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i=sc.nextInt();
        int e=sc.nextInt();
        int f;
        if(e>=0 && i>=0)
        {
            if(e>i)
            {
                f=((e-i)*100)/i;
                System.out.println("Profit - "+f+"%");
            }
            else if(i>e)
            {
                f=((i-e)*100)/i;
                System.out.println("Loss - "+f+"%");
            }
            else if(i==e)
            {
            System.out.println("No Profit, No Loss");
            }
        }
        else
        {
            System.out.println("Invalid Input");
        }
       
    }
}
