# Pattern - Decremental Pyramid Pattern

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Imagine you are designing a dynamic number pattern for a marketing campaign that displays countdowns or progressive numerical sequences. The number pattern is designed to show a countdown or a sequence of operations, where the numbers decrease in a pyramid shape. This could be used in advertisements, digital signage, or educational applications that teach sequences and formatting.

 **Input Format** 

The input consists of a single integer n which represents the starting number for the top-most row of the pyramid. The pyramid will decrement by 1 for each subsequent row.

 **Constraints** 

NA

 **Output Format** 

The program should print the pattern in a decremental pyramid shape, with each number separated by an asterisk (*).

 **Sample Input 0** 

```
4

```

 **Sample Output 0** 

```
10 *9* 8*7
6 *5* 4
3*2
1

```

 **Explanation 0** 

- The pattern starts at 10, and the numbers decrease by 1 for each row.
- The first row has 4 numbers: 10 *9* 8*7
- The second row has 3 numbers: 6 *5* 4
- The third row has 2 numbers: 3*2
- The fourth row has 1 number: 1

 **Sample Input 1** 

```
2

```

 **Sample Output 1** 

```
3*2
1

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T06:04:57.172Z  

```java
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++)
        {
            sum+=i;
        }
        for(int j=n;j>0;j--)
        {
            for(int k=0;k<j;k++)
            {
                System.out.print(sum);
                if(k<j-1)
                {
                    System.out.print("*");
                }
                sum-=1;
            }
            System.out.println();
        }
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/pattern-decremental-pyramid-pattern/problem)