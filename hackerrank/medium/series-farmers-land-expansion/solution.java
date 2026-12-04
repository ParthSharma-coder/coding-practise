import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int sum=4;
        for(int i=1;i<=n;i++)
        {
            System.out.print(sum+" ");
            sum+=i*i;
        }
        
    }
}
