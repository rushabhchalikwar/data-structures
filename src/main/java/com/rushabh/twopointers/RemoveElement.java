package com.rushabh.twopointers;

/*
 * Given an integer array nums and an integer val, remove all occurrences of val in nums in-place.
 * The relative order of the elements may be changed.
 *
 *
 * Example 1:
 * Input: nums = [3,2,2,3], val = 3
 * Output: 2, nums = [2,2,_,_]
 * Explanation: Your function should return k = 2, with the first two elements of nums being 2.
 * It does not matter what you leave beyond the returned k (hence they are underscores).
 *
 * Note: Move all elements that are equal to val to the end of the array
 * and return the number of elements that are not equal to val.
 *
 *
 * https://leetcode.com/problems/remove-element/
 */
public class RemoveElement {
  public int removeElement(int[] nums, int val) {
    int left = 0;
    int right = nums.length - 1;

    while (left <= right) {
      if (nums[left] == val) {
        int temp = nums[right];
        nums[right] = nums[left];
        nums[left] = temp;
        right--;
      } else {
        left++;
      }
    }
    return left;
  }
}
