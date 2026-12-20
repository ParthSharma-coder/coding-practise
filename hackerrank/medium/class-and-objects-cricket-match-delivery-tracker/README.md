# Class and Objects - Cricket Match Delivery Tracker

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Imagine you're developing a Cricket Match Delivery Tracker system for a sports analytics company. This system helps track and display key details of each delivery (ball) bowled in a cricket match. For each delivery, the system records details like the over number, ball number, the number of runs scored, and the players involved (batsman, bowler, and non-striker).

This tool is useful for match commentators, statisticians, and coaches who want to log every ball and analyze the match in real-time. Your task is to develop an object-oriented program to input delivery details and display them in a user-friendly format.

 **Program Specifications** 

Class Name: Delivery

- Member Variables:
- Long Over (to store the over number).
- Long Ball (to store the ball number).
- Long Runs (to store the runs scored on that delivery).
- String Batsman (to store the name of the batsman).
- String Bowler (to store the name of the bowler).
- String NonStriker (to store the name of the non-striker).
- Method:
- void displayDeliveryDetails() (to display the details of the delivery).

Class Name: Main

- This class contains the main method to interact with the user and test the Delivery class.

 **Input Format** 

- The user is prompted to enter the over number (Long).
- Next, the user is asked to input the ball number (Long).
- The user is then prompted to enter the runs scored (Long).
- The user is asked to input the batsman’s name (String).
- The user is prompted to enter the bowler’s name (String).
- Finally, the user is asked to input the non-striker’s name (String).

 **Constraints** 

NA

 **Output Format** 

- The output should display the details of the delivery in a structured format, with each piece of information labeled (Over, Ball, Runs, Batsman, Bowler, NonStriker).
- Each label and its corresponding value should be separated by a colon (:) and a space.
- The output should be printed on separate lines.

 **Sample Input 0** 

```
1
1
0
Virat Kohli
Jasprit Bumrah
Rohit Sharma

```

 **Sample Output 0** 

```
Enter the over
Enter the ball
Enter the runs
Enter the batsman name
Enter the bowler name
Enter the nonStriker name
Delivery Details :
Over : 1
Ball : 1
Runs : 0
Batsman : Virat Kohli
Bowler : Jasprit Bumrah
NonStriker : Rohit Sharma

```

 **Sample Input 1** 

```
5
3
6
AB de Villiers
Pat Cummins
David Warner

```

 **Sample Output 1** 

```
Enter the over
Enter the ball
Enter the runs
Enter the batsman name
Enter the bowler name
Enter the nonStriker name
Delivery Details :
Over : 5
Ball : 3
Runs : 6
Batsman : AB de Villiers
Bowler : Pat Cummins
NonStriker : David Warner

```

## Solution

**Language:** Java  
**Runtime:** . s  
**Memory:** N/A  
**Submitted:** 2026-12-20T16:22:39.016Z  

```java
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

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/class-and-objects-cricket-match-delivery-tracker/problem)