/* Day 1 – Question 5/5
Basic Level
Voting Eligibility
Question: Write pseudocode to check whether a person is eligible to vote or not.

Example:
Input:
age = 20

Output:
Eligible to vote


Hint:
- Use IF-ELSE.
- Voting eligibility condition: age must be 18 or above.

  Pseudocode 

  Small mistake
Tumne condition age > 18 likhi hai.

Lekin question ke according 18 years wale person bhi eligible hain.

Isliye condition hogi:

age >= 18

Correct pseudocode:  */
START
INPUT age

IF age >= 18
    PRINT "Eligible to vote"
ELSE
    PRINT "Not eligible to vote"

STOP


/* Dry Run
Age	Result
16	Not eligible
18	Eligible
20	Eligible */
  
