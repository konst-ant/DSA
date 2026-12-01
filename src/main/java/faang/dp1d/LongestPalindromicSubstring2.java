
package faang.dp1d;

public class LongestPalindromicSubstring2 {

	public String longestPalindrome(String s) {
		if (s == null || s.length() < 1) {
			return "";
		}

		int[] longest = {0, 0};

		for (int i = 0; i < s.length(); i++) {
			int[] pair1 = expandAroundCenter(s, i, i);
			int[] pair2 = expandAroundCenter(s, i, i + 1);

			int len1 = pair1[1] - pair1[0] + 1;
			int len2 = pair2[1] - pair2[0] + 1;
			int maxLen = longest[1] - longest[0] + 1;

			if (len1 > maxLen) {
				longest = pair1;
				maxLen = len1;
			}

			if (len2 > maxLen) {
				longest = pair2;
			}
		}

		return s.substring(longest[0], longest[1] + 1);
	}

	private int[] expandAroundCenter(String s, int left, int right) {
		while (left >= 0 && right < s.length()
				&& s.charAt(left) == s.charAt(right)) {
			left--;
			right++;
		}

		// Return the last valid palindrome boundaries.
		return new int[]{left + 1, right - 1};
	}

	public static void main(String[] args) {
		LongestPalindromicSubstring solution =
				new LongestPalindromicSubstring();

		System.out.println(solution.longestPalindrome("babad"));
		System.out.println(solution.longestPalindrome("cbbd"));
		System.out.println(solution.longestPalindrome("a"));
	}
}
