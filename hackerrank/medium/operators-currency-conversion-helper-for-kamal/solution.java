import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
       int dollar1=sc.nextInt();
       int cent1=sc.nextInt();
       int dollar2=sc.nextInt();
       int cent2=sc.nextInt();
       
       int dollarf= dollar1 + dollar2 + ((cent1+cent2)/100);
       int centf= (cent1+cent2)%100;
       
       System.out.println(dollarf);
       System.out.println(centf);
    }
}
