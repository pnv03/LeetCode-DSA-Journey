# 1342. Number of Steps to Reduce a Number to Zero

- **Platform:** LeetCode
- **Difficulty:** Easy
- **Topic:** Basics
- **Language:** Java
- **Status:** Solved

## 🔗 Problem Link
[Number of Steps to Reduce a Number to Zero](https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/)

## 💡 Approach
1. Start with the given number.
2. If the number is even, divide it by 2.
3. If the number is odd, subtract 1.
4. Increment the step counter after each operation.
5. Repeat until the number becomes zero.
6. Return the total number of steps.

## ⏱️ Complexity Analysis
- **Time Complexity:** O(log n)
- **Space Complexity:** O(1)

## 📚 Key Learning
Learned how to use conditional statements and loops to repeatedly perform operations until a specific condition is met.

## 💻 Solution
[View Java Solution](Solution.java)
