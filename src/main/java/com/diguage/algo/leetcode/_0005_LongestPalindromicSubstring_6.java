package com.diguage.algo.leetcode;

public class _0005_LongestPalindromicSubstring_6 {
  // tag::answer[]

  /**
   * @author D瓜哥 · https://www.diguage.com
   * @since 2026-12-01 22:24:24
   */
  public String longestPalindrome(String s) {
    String result = s.substring(0, 1);
    for (int i = 0; i < s.length(); i++) {
      String palindrome = longestPalindrome(s, i);
      if (palindrome.length() > result.length()) {
        result = palindrome;
      }
    }
    return result;
  }

  private String longestPalindrome(String s, int index) {
    String result = "";
    for (int j = index, i = index; 0 <= j && i < s.length(); j--, i++) {
      if (s.charAt(i) != s.charAt(j)) {
        break;
      }
      if (i - j + 1 > result.length()) {
        result = s.substring(j, i + 1);
      }
    }
    for (int i = index, j = index + 1; 0 <= i & j < s.length(); i--, j++) {
      if (s.charAt(i) != s.charAt(j)) {
        break;
      }
      if (j - i + 1 > result.length()) {
        result = s.substring(i, j + 1);
      }
    }
    return result;
  }
  // end::answer[]
  static void main() {
    new _0005_LongestPalindromicSubstring_6().longestPalindrome("cbbd");
  }
}
