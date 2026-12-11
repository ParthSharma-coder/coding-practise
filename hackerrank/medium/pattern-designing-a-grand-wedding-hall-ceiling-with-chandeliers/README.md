# Pattern - Designing a Grand Wedding Hall Ceiling with Chandeliers

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Imagine you are an interior designer tasked with decorating the ceiling of a grand wedding hall. The chandeliers need to be arranged in a full pyramid pattern to create a captivating visual effect when viewed from below. The number of chandeliers in each row increases symmetrically from the top to the bottom, forming a perfect pyramid structure that illuminates the entire space evenly and beautifully.

Your goal is to write a program that generates and simulates the chandelier arrangement in the form of a full pyramid pattern using asterisks (*) to represent the chandeliers.

You are given the number of rows for the pyramid pattern. Write a program to generate and display a full pyramid pattern using asterisks (*), where the number of asterisks increases symmetrically in each row to create a pyramid effect.

 **Input Format** 

The input consists of a single integer n that denotes the number of rows in the pyramid.

 **Constraints** 

NA

 **Output Format** 

Print the full pyramid pattern using asterisks (*), with each row aligned symmetrically to form a pyramid.

 **Sample Input 0** 

```
5

```

 **Sample Output 0** 

```
        * 
       **  * 
     **   **  * 
   **   **   **  * 
 **   **   **   **  * 

```

 **Explanation 0** 

- For n = 5, the pattern consists of 5 rows.
- The first row has one asterisk (*), centered to form the top of the pyramid.
- The second row has three asterisks, and so on, until the fifth row, which has nine asterisks.
- The pyramid pattern is symmetric, with spaces added to the left of the asterisks to create the pyramid shape.

 **Sample Input 1** 

```
2

```

 **Sample Output 1** 

```
  *
 **  *

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T17:15:12.091Z  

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
        int l=0;
        for(int i=0;i<n*2;i=i+2)
        {
            for(int j=n-1;j>l;j--)
            {
                System.out.print("  ");
            }
            l=l+1;
            for(int k=0;k<i+1;k++)
            {
                System.out.print("* ");
            }
            System.out.println();
            
        }
       
        
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/pattern-designing-a-grand-wedding-hall-ceiling-with-chandeliers/problem)