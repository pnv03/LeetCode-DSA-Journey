# 2520. Count the Digits That Divide a Number

- **Platform:** LeetCode
- **Difficulty:** Easy
- **Topic:** Basics, Mathematics
- **Language:** Java
- **Status:** Solved

## 🔗 Problem Link
[Count the Digits That Divide a Number](https://leetcode.com/problems/count-the-digits-that-divide-a-number/)

## 💡 Approach
1. Store the original number.
2. Extract each digit using the modulo operator (`% 10`).
3. Check whether the digit divides the original number without leaving a remainder.
4. Increment the count whenever the condition is satisfied.
5. Remove the last digit using integer division (`/ 10`).
6. Return the total count.

## ⏱️ Complexity Analysis
- **Time Complexity:** O(log n)
- **Space Complexity:** O(1)

## 📚 Key Learning
Learned digit extraction using modulo and division operators and how to iterate through the digits of a number.

## 💻 Solution
[View Java Solution](Solution.java)
