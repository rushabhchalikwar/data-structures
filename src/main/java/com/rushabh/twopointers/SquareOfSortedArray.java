package com.rushabh.twopointers;

/*
 * Given an integer array nums sorted in non-decreasing order, return an array of the
 * squares of each number sorted in non-decreasing order.
 *
 * Example 1:
 *
 * Input: nums = [-4,-1,0,3,10]
 * Output: [0,1,9,16,100]
 * Explanation: After squaring, the array becomes [16,1,0,9,100].
 * After sorting, it becomes [0,1,9,16,100].
 * Example 2:
 *
 * Input: nums = [-7,-3,2,3,11]
 * Output: [4,9,9,49,121]
 *
 * Note: Both ends of the array are compared and the larger one is added to the new list.
 * This is done because the array is sorted in non-decreasing order,
 * so the largest squares will be at the ends of the array.
 *
 * https://leetcode.com/problems/squares-of-a-sorted-array/
 *
 */

public class SquareOfSortedArray {
  public int[] sortedSquares(int[] nums) {
    int left = 0;
    int right = nums.length - 1;
    int[] newList = new int[nums.length];
    int count = nums.length - 1;

    while (left <= right) {
      if (Math.pow(nums[left], 2) > Math.pow(nums[right], 2)) {
        newList[count] = (int) Math.pow(nums[left], 2);
        left++;
      } else {
        newList[count] = (int) Math.pow(nums[right], 2);
        right--;
      }
      count--;
    }
    return newList;
  }
}
