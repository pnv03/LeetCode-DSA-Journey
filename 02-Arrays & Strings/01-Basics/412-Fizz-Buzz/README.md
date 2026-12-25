## 412. Fizz Buzz

**Platform:** LeetCode  
**Difficulty:** Easy  
**Topic:** Arrays, Strings, Basics  
**Language:** Java  
**Status:** Solved

🔗 **Problem Link**

[Fizz Buzz](https://leetcode.com/problems/fizz-buzz/)

💡 **Approach**

- Create a string array `answer` of size `n` to store the results.
- Iterate from `1` to `n` using a loop.
- Check if the current number is divisible by both `3` and `5`.
- If true, assign `"FizzBuzz"` to the corresponding array position.
- Otherwise, check if the number is divisible by `3` and assign `"Fizz"`.
- If the number is divisible by `5`, assign `"Buzz"`.
- If none of the conditions are true, convert the number to a string and assign it to the array.
- Return the `answer` array.

⏱️ **Complexity Analysis**

- **Time Complexity:** O(n) – Iterate through numbers from `1` to `n`, processing each number once.
- **Space Complexity:** O(n) – Create an additional string array of size `n` to store the results.

📚 **Key Learning**

Learned how to use conditional statements, the modulo (`%`) operator, and array manipulation to solve problems involving divisibility and string operations.

## 💻 Solution

[View Java Solution](Solution.java)
