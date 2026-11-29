import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double principal=sc.nextInt();
        double rate=sc.nextInt();
        double time=sc.nextInt();
        double interest= (principal*rate*time)/100;
        double discount= interest * 2/100;
        double finalamt =interest+principal-discount;
        System.out.printf("Interest: %.2f\n",interest);
        System.out.printf("Total Amount: %.2f\n",(interest+principal));
        System.out.printf("Discount: %.2f\n",discount);
        System.out.printf("Final Settlement Amount: %.2f\n",finalamt);
        
        
        
    }
}
