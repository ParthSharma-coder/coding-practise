import java.io.*;
import java.util.*;

public class Solution {
    
    static int stringlength(String s)
    {
        if(s.equals(""))
        {
            return 0;
        }
        return 1+ stringlength(s.substring(1));
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(stringlength(s));
    }
}
