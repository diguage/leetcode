package com.diguage.algo.leetcode;

public class _0011_ContainerWithMostWater_5 {
  // tag::answer[]

  /**
   * @author D瓜哥 · https://www.diguage.com
   * @since 2026-11-30 22:21:18
   */
  public int maxArea(int[] height) {
    int result = 0;
    int left = 0, right = height.length - 1;
    while (left < right) {
      int heigh = Math.min(height[left], height[right]);
      int area = heigh * (right - left);
      result = Math.max(result, area);
      if (height[left] < height[right]) {
        left++;
      } else {
        right--;
      }
    }
    return result;
  }
  // end::answer[]
}
