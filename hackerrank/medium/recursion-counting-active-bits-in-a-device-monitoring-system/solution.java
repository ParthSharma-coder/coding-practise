import java.io.*;
import java.util.*;

public class Solution {

    static int bitcount(int n)
    {
        if(n==0)
        {
            return 0;
        }
        return n%2 + bitcount(n/2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(bitcount(n));
    }
}
