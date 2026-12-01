import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r1=sc.nextInt();
        int n=sc.nextInt();
        int r2=sc.nextInt();
        int x=sc.nextInt();
        int charges;
        if((n*60)<x)
        {
            int a= (int)Math.ceil(x/60.0);
            charges= (r1*n) + (r2*(a - n));
        }
        else
        {
            charges = r1*n;
        }
        System.out.println(charges);
    }
}
