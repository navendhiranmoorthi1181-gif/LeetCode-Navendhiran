// Last updated: 12/23/2026, 10:25:02 AM
1class Solution {
2    public String longestPalindrome(String s) {
3
4        String ans = "";
5
6        for (int i = 0; i < s.length(); i++) {
7
8            int left = i;
9            int right = i;
10
11            while (left >= 0 && right < s.length()
12                    && s.charAt(left) == s.charAt(right)) {
13                left--;
14                right++;
15            }
16
17            String temp = s.substring(left + 1, right);
18
19            if (temp.length() > ans.length()) {
20                ans = temp;
21            }
22
23            left = i;
24            right = i + 1;
25
26            while (left >= 0 && right < s.length()
27                    && s.charAt(left) == s.charAt(right)) {
28                left--;
29                right++;
30            }
31
32            temp = s.substring(left + 1, right);
33
34            if (temp.length() > ans.length()) {
35                ans = temp;
36            }
37        }
38
39        return ans;
40    }
41}