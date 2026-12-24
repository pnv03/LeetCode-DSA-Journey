class Solution {
    public int[] shuffle(int[] nums, int n) {
        int limit = 2 * n;
        int[] answer = new int[limit];
        int index = 0;
        for (int i = 0; i < limit; i = i + 2) {
            answer[i] = nums[index];
            answer[i+1] = nums[index + n];
            index++;
        }
        return answer;
    }
}