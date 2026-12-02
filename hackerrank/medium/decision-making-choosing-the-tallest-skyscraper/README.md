# Decision Making - Choosing the Tallest Skyscraper

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

A city planning committee is considering three skyscraper designs for a new urban development project. To make the most impactful statement in the city's skyline, they need to select the tallest skyscraper from the proposed designs. Each skyscraper's height in meters is provided as input. Your task is to write a program that helps the committee determine which skyscraper is the tallest.

 **Input Format** 

Three integers, height1, height2, and height3, representing the heights of the three skyscrapers.

 **Constraints** 

NA

 **Output Format** 

Print the height of the tallest skyscraper as an integer.

 **Sample Input 0** 

```
250 300 275

```

 **Sample Output 0** 

```
300

```

 **Explanation 0** 

The heights of the skyscrapers are 250m, 300m, and 275m. The tallest one is 300m.

 **Sample Input 1** 

```
450 450 400

```

 **Sample Output 1** 

```
450

```

 **Explanation 1** 

The heights of the skyscrapers are 450m, 450m, and 400m. The tallest one is 450m.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T16:25:13.349Z  

```java
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if(a>=b && a>=c)
        {
            System.out.println(a);
        }
        else if(b>=c)
        {
            System.out.println(b);
        }
        else 
        {
            System.out.println(c);
        }
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/decision-making-choosing-the-tallest-skyscraper/problem)