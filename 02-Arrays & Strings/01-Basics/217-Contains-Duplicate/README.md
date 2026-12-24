## 217. Contains Duplicate

**Platform:** LeetCode  
**Difficulty:** Easy  
**Topic:** Arrays, HashSet  
**Language:** Java  
**Status:** Solved

🔗 **Problem Link**

[Contains Duplicate](https://leetcode.com/problems/contains-duplicate/)

💡 **Approach**

- Create a `HashSet` to store the elements encountered in the array.
- Iterate through the array using an enhanced for loop.
- For each element, check whether it already exists in the HashSet.
- If the element is already present, return `true` because a duplicate exists.
- Otherwise, add the element to the HashSet.
- If the loop completes without finding any duplicates, return `false`.

⏱️ **Complexity Analysis**

- **Time Complexity:** O(n) – Iterate through the array once. HashSet operations take O(1) average time.
- **Space Complexity:** O(n) – In the worst case, the HashSet stores all elements of the array.

📚 **Key Learning**

Learned how to use `HashSet` to efficiently identify duplicate elements in an array and how to check whether an element already exists in a collection.

## 💻 Solution

[View Java Solution](Solution.java)
