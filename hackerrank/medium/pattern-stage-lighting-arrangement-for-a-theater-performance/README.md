# Pattern - Stage Lighting Arrangement for a Theater Performance

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Imagine you are a lighting designer for a theater performance. You are responsible for arranging stage lights in a specific triangular pattern to create a dramatic effect. The lights need to be arranged in the form of a left-aligned half pyramid pattern, where the number of lights in each row increases as you go down. The top row has one light, and each subsequent row has one additional light, arranged symmetrically to create a stunning visual.

Your task is to write a program to simulate the arrangement of lights as shown in the left-aligned half pyramid pattern, with each row shifted to the left for visual effect.

You are given the number of rows for the pyramid pattern. Write a program to generate and display the left-aligned half pyramid pattern using asterisks (*) to represent the lights.

 **Input Format** 

The input consists of a single integer n that denotes the number of rows in the pyramid.

 **Constraints** 

NA

 **Output Format** 

Print the left-aligned half pyramid pattern using asterisks (*), with each row properly shifted to create the desired effect.

 **Sample Input 0** 

```
5

```

 **Sample Output 0** 

```
        * 
       **  
     **  * 
   **   **  
 **   **  * 

```

 **Explanation 0** 

- For n = 5, the pattern consists of 5 rows.
- The first row has one asterisk (*), and it is shifted to the right to align with the pyramid shape.
- The second row has two asterisks, and so on, until the fifth row, which has five asterisks.
- The pyramid pattern is left-aligned with increasing asterisks in each row and appropriate spaces for alignment.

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
**Submitted:** 2026-12-05T06:01:07.811Z  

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
        int p=n-1;
        for(int i=0;i<n;i++)
        {
            for(int j=p;j>0;j--)
            {
                System.out.print("  ");
            }
            for(int k=0;k<i+1;k++)
            {
                System.out.print("* ");
            }
            System.out.println();
            p=p-1;
        }
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/pattern-stage-lighting-arrangement-for-a-theater-performance/problem)