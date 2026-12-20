import java.io.*;
import java.util.*;

public class Solution {
    static int power(int e)
    {
        if(e==0)
        {
            return 1;
        }
        return 2* power(e-1);
    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int e=sc.nextInt();
       System.out.println(power(e));
    }
}
