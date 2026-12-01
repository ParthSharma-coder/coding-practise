import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        if((n/1000)==0 && n>=100 )
        {
            int t= (n/10) %10;
            if((t%3)==0)
            {
                System.out.println("Trendy Number");
            }
            else
            {
                System.out.println("Not a Trendy Number");
            }
        }
        else
        {
            System.out.println("Invalid Number");
        }
    }
}
