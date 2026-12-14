package org.kybprototyping.problems;

import java.util.Arrays;

final class FindThePowerOfKSizeSubarraysII {
  private FindThePowerOfKSizeSubarraysII() {
  }

  public int[] resultsArray(int[] nums, int k) {
    if (k == 1) {
      return nums;
    }
    int[] answer = new int[nums.length - k + 1];
    Arrays.fill(answer, -1);
    int answerIx = 0;
    int left = 0;
    for (int right = 1; right < nums.length; right++) {
      if (nums[right] - 1 != nums[right - 1]) {
        answerIx += right - left;
        left = right;
      } else if (right - left + 1 == k) {
        answer[answerIx++] = nums[right];
        left++;
      }
    }
    return answer;
  }
}
