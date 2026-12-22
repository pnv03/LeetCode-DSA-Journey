Count the Digits That Divide a Number
Platform: LeetCode
Problem Number: 2520
Difficulty: Easy
Topic: Basics, Mathematics
Language: Java
Status: Solved
Problem Link

Count the Digits That Divide a Number - LeetCode

Approach
Store the original number.
Extract each digit using the modulo operator (% 10).
Check whether the digit divides the original number without leaving a remainder.
Increment the count whenever the condition is satisfied.
Remove the last digit using integer division (/ 10).
Return the total count.
Complexity Analysis
Time Complexity: O(log n)
Space Complexity: O(1)
Key Learning

Learned digit extraction using modulo and division operators and how to iterate through the digits of a number.

Solution

View Java Solution
