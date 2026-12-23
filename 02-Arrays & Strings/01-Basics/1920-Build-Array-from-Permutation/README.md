## 1920. Build Array from Permutation

**Platform:** LeetCode  
**Difficulty:** Easy  
**Topic:** Arrays, Basics  
**Language:** Java  
**Status:** Solved

🔗 **Problem Link**

[Build Array from Permutation](https://leetcode.com/problems/build-array-from-permutation/)

💡 **Approach**

- Create a new array `ans` of the same length as `nums`.
- Iterate through the array using a loop.
- For each index `i`, assign `nums[nums[i]]` to `ans[i]`.
- Return the resulting array.

⏱️ **Complexity Analysis**

- **Time Complexity:** O(n) – Iterate through the array once.
- **Space Complexity:** O(n) – Create an additional array to store the result.

📚 **Key Learning**

Learned how to access array elements using nested indexing and how to build a new array based on the values of an existing array.

## 💻 Solution

[View Java Solution](Solution.java)
