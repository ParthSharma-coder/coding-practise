# Pattern - Stacking Boxes in a Warehouse

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Imagine you are working as a warehouse manager responsible for stacking and arranging boxes to optimize the storage space. Due to space constraints, you have to arrange the boxes in an inverted right half pyramid pattern. The tallest stack is at the start, and as you move to the right, the height of the stacks decreases. This arrangement ensures efficient use of space and easy access to all boxes.

Your task is to write a program to simulate this stacking arrangement using an inverted right half pyramid pattern of asterisks (*), where each asterisk represents a box.

You are given the number of rows that represent the height of the initial stack of boxes. Write a program to generate and display the inverted right half pyramid pattern using asterisks (*), where the height of the pyramid decreases from left to right.

 **Input Format** 

The input consists of a single integer n that denotes the number of rows (or the height of the first stack).

 **Constraints** 

NA

 **Output Format** 

Print the inverted right half pyramid pattern using asterisks (*).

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
- The first row has 5 asterisks, the second row has 4 asterisks, and so on, until the last row, which has only 1 asterisk.
- This arrangement simulates how boxes are stacked in decreasing height to optimize space.

 **Sample Input 1** 

```
1

```

 **Sample Output 1** 

```
*

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T05:47:31.612Z  

```java
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=n;i>0;i--)
        {
            for(int j=0;j<i;j++)
            {
                System.out.print("* ");
            }
            System.out.println("  ");
            
        }
        
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/pattern-stacking-boxes-in-a-warehouse/problem)