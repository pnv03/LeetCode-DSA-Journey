class Solution {
    public int countDigits(int num) {
        int newNum = num;
        int count = 0;

        while(newNum != 0) {
            int digit = newNum % 10;
            newNum = newNum / 10;

            if(digit != 0 && num % digit == 0) {
                count++;
            }
        }

        return count;
    }
}