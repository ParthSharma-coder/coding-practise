import java.io.*;
import java.util.*;


class Delivery
{
    
    Long over,ball,runs;
    String batsman,bowler,nonstriker;
    Delivery(long o,long b,long r,String ba,String bo,String ns)
    {
        over=o;
        ball=b;
        runs=r;
        batsman=ba;
        bowler=bo;
        nonstriker=ns;
        
    }
    void displayDeliveryDetails()
    {
        System.out.println("Delivery Details :");
        System.out.println("Over : "+over);
        System.out.println("Ball : "+ball);
        System.out.println("Runs : "+runs);
        System.out.println("Batsman : "+batsman);
        System.out.println("Bowler : "+bowler);
        System.out.println("NonStriker : "+nonstriker);
    }
    
};
public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the over");
       int over=sc.nextInt();
       System.out.println("Enter the ball");
       int ball=sc.nextInt();
       System.out.println("Enter the runs");
       int runs=sc.nextInt();
       sc.nextLine();
       System.out.println("Enter the batsman name");
       String batsman=sc.nextLine();
       System.out.println("Enter the bowler name");
       String bowler=sc.nextLine();
       System.out.println("Enter the nonStriker name");
       String nonstriker=sc.nextLine();
       
       Delivery p = new Delivery(over,ball,runs,batsman,bowler,nonstriker);
       p.displayDeliveryDetails();
    }
}
