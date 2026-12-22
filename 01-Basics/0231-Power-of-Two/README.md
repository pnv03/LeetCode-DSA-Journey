# 231. Power of Two

- **Platform:** LeetCode
- **Difficulty:** Easy
- **Topic:** Basics, Bit Manipulation
- **Language:** Java
- **Status:** Solved

## 🔗 Problem Link
[Power of Two](https://leetcode.com/problems/power-of-two/)

## 💡 Approach
1. Check whether the number is positive.
2. A power of two has exactly one set bit in its binary representation.
3. Use the bitwise expression `n & (n - 1)` to check this condition.
4. If the result is zero and the number is positive, it is a power of two.

## ⏱️ Complexity Analysis
- **Time Complexity:** O(1)
- **Space Complexity:** O(1)

## 📚 Key Learning
Learned binary representation and how bitwise AND can be used to identify powers of two.

## 💻 Solution
[View Java Solution](Solution.java)
