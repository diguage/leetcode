package com.diguage.algo.leetcode;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class _0017_LetterCombinationsOfAPhoneNumber_3 {

  // tag::answer[]

  /**
   * @author D瓜哥 · https://www.diguage.com
   * @since 2026-11-29 22:47:05
   */
  public List<String> letterCombinations(String digits) {
    Map<Integer, String> map = Map.of(
      2, "abc",
      3, "def",
      4, "ghi",
      5, "jkl",
      6, "mno",
      7, "pqrs",
      8, "tuv",
      9, "wxyz");
    char[] chars = digits.toCharArray();
    List<String> result = new ArrayList<>();
    result.add("");
    for (char c : chars) {
      String s = map.get(c - '0');
      List<String> next = new ArrayList<>(result.size() * s.length());
      for (char c1 : s.toCharArray()) {
        for (String string : result) {
          next.add(string + c1);
        }
      }
      result = next;
    }
    return new ArrayList<>(result);
  }
  // end::answer[]
}
