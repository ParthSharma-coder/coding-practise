# Pattern - Audience Arrangement in a Concert Hall

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Imagine you are organizing a concert in a large hall, and you need to arrange the seating in a specific pattern for visual appeal. The seating arrangement should be such that the number of seats decreases row by row, starting from the left side. This pattern allows for a clear view of the stage and provides an organized seating structure.

Your task is to write a program to simulate this seating arrangement using an inverted left half pyramid pattern of asterisks (*), where each asterisk represents a seat.

You are given the total number of rows of seats in the concert hall. Write a program to display an inverted left half pyramid pattern using asterisks (*). The number of seats decreases in each row, starting from the left side.

 **Input Format** 

The input consists of a single integer n that denotes the number of rows of seats.

 **Constraints** 

NA

 **Output Format** 

Print the inverted left half pyramid pattern using asterisks (*), arranged from left to right.

 **Sample Input 0** 

```
5

```

 **Sample Output 0** 

```
 **   **  * 
   **   **  
     **  * 
       **  
        * 

```

 **Explanation 0** 

- For n = 5, the pattern consists of 5 rows.
- The first row has 5 seats (asterisks) aligned to the left, the second row has 4 seats, and so on, with each row starting further to the right.
- This arrangement simulates how seats are arranged for a better view of the stage, reducing the number of seats as you move to the back of the hall.

 **Sample Input 1** 

```
2

```

 **Sample Output 1** 

```
 **  
  * 

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T05:52:18.703Z  

```java
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
      Scanner sc =new Scanner(System.in);
      int n=sc.nextInt();
      int p=0;
      for(int i=n;i>0;i--)
      {
        for(int j=0;j<p;j++)
        {
            System.out.print("  ");
        }
        for(int k=n;k>p;k--)
        {
            System.out.print("* ");
        }
        p=p+1;
        System.out.println();
      }
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/pattern-audience-arrangement-in-a-concert-hall/problem)