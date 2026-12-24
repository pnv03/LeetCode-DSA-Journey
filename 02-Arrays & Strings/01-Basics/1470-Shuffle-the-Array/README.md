## 1470. Shuffle the Array

**Platform:** LeetCode  
**Difficulty:** Easy  
**Topic:** Arrays, Basics  
**Language:** Java  
**Status:** Solved

🔗 **Problem Link**

[Shuffle the Array](https://leetcode.com/problems/shuffle-the-array/)

💡 **Approach**

- Create a new array `answer` of size `2 * n`.
- Initialize an index variable `index` to track elements from the first half of `nums`.
- Iterate through the array using a loop, incrementing `i` by 2.
- Assign `nums[index]` to `answer[i]`.
- Assign `nums[index + n]` to `answer[i + 1]`.
- Increment `index` to move to the next pair of elements.
- Return the shuffled array.

⏱️ **Complexity Analysis**

- **Time Complexity:** O(n) – Iterate through the array once, processing each pair of elements.
- **Space Complexity:** O(n) – Create an additional array of size `2 * n` to store the shuffled result.

📚 **Key Learning**

Learned how to rearrange array elements using index manipulation and how to combine two halves of an array into an alternating sequence.

## 💻 Solution

[View Java Solution](Solution.java)
