## 1929. Concatenation of Array

**Platform:** LeetCode  
**Difficulty:** Easy  
**Topic:** Arrays, Basics  
**Language:** Java  
**Status:** Solved

🔗 **Problem Link**

[Concatenation of Array](https://leetcode.com/problems/concatenation-of-array/)

💡 **Approach**

- Calculate the length of the input array `nums`.
- Create a new array `ans` of size `2 * n`.
- Iterate through the input array.
- Copy each element into two positions:
  - `ans[i] = nums[i]`
  - `ans[i + n] = nums[i]`
- Return the concatenated array.

⏱️ **Complexity Analysis**

- **Time Complexity:** O(n) – Iterate through the input array once.
- **Space Complexity:** O(n) – Create a new array of size `2 * n`.

📚 **Key Learning**

Learned how to concatenate arrays by copying elements into a new array and how to access array positions using index offsets.

## 💻 Solution

[View Java Solution](Solution.java)
