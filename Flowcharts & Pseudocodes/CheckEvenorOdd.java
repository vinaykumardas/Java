/* Day 1 – Question 3/5
Basic Level
Check Even or Odd
Question: Write pseudocode to check whether a given number is EVEN or ODD.

Example:
Input:  8
Output: Even Number


Hint:
- Use IF-ELSE.
- Remember the modulus operator %.
- If remainder is 0, the number is even.

Mistakes samjho
1. LET n % 2 = 0

Ye condition nahi hai. Isko IF ke andar check karna hai.

2. n / 2 = 0

Yahan / division hai. Humein % modulus use karna hai.
- / gives quotient.
- % gives remainder.
Example:
Expression	Result
8 / 2	4
8 % 2	0
7 % 2	1

Correct pseudocode   */
START
INPUT n

IF n % 2 == 0
    PRINT "Even"
ELSE
    PRINT "Odd"

STOP
