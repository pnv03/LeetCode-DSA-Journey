# 1281. Subtract the Product and Sum of Digits of an Integer

- **Platform:** LeetCode
- **Difficulty:** Easy
- **Topic:** Basics, Mathematics
- **Language:** Java
- **Status:** Solved

## 🔗 Problem Link
[Subtract the Product and Sum of Digits of an Integer](https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/)

## 💡 Approach
1. Initialize two variables: product and sum.
2. Extract each digit using the modulo operator (`% 10`).
3. Multiply the digit with the product variable.
4. Add the digit to the sum variable.
5. Remove the last digit using integer division (`/ 10`).
6. Repeat until all digits are processed.
7. Return the difference between product and sum.

## ⏱️ Complexity Analysis
- **Time Complexity:** O(log n)
- **Space Complexity:** O(1)

## 📚 Key Learning
Learned how to extract individual digits and perform multiple arithmetic operations while traversing a number.

## 💻 Solution
[View Java Solution](Solution.java)
