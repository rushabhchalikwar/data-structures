package com.rushabh.twopointers;

import java.util.Arrays;

/*
 * You are given a 0-indexed integer array skill of length n, where skill[i] represents the skill level of the ith player.
 * Divide the players into teams of two to play a game. The total skill of a team is equal to the product of the skill levels of the players on that team.
 * The chemistry of a team is equal to the sum of the skill levels of the players on that team.
 * Return the sum of the chemistry of all teams if it is possible to divide all players into teams, or return -1 if it is not possible to divide all players into teams.
 *
 * Example 1:
 * Input: skill = [3,2,5,1,3,4]
 * Output: 22
 * Explanation:
 * We can divide the players into the following teams:
 * - 0th player and 3rd player with chemistry = 3 + 1 = 4
 * - 1st player and 5th player with chemistry = 2 + 4 = 6
 * - 2nd player and 4th player with chemistry = 5 + 3 = 8
 * The sum of the chemistry of all teams is equal to 4 + 6 + 8 = 18.
 *
 *Note: It is always optimal to pair the weakest available player with the strongest available player.
 *
 * https://leetcode.com/problems/divide-players-into-teams-of-equal-skill/description/
 *
 */
public class DividePlayerSkill {
  public long dividePlayers(int[] skill) {
    Arrays.sort(skill);

    int left = 0;
    int right = skill.length - 1;
    int prevTarget = skill[left] + skill[right];
    long totalChemistry = 0;

    while (left <= right) {
      if (prevTarget == skill[left] + skill[right]) {
        totalChemistry += skill[left] * skill[right];
      } else {
        return -1;
      }
      prevTarget = skill[left] + skill[right];
      left++;
      right--;
    }
    return totalChemistry;
  }
}
