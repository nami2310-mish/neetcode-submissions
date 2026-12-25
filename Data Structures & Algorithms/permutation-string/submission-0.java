class Solution {
    public boolean checkInclusion(String s1, String s2) {
       int n = s1.length();
        int m = s2.length();

        // Phase 0: s1 can't fit inside a shorter s2
        if (n > m) return false;

        int[] target = new int[26];   // letter counts of s1 (never changes)
        int[] window = new int[26];   // letter counts of the current window in s2

        // Phase 1: count s1, and count the first window s2[0..n-1]
        for (int i = 0; i < n; i++) {
            target[s1.charAt(i) - 'a']++;
            window[s2.charAt(i) - 'a']++;
        }
        if (Arrays.equals(target, window)) return true;

        // Phase 2: slide the window one step at a time
        for (int i = n; i < m; i++) {
            window[s2.charAt(i) - 'a']++;       // letter entering on the right
            window[s2.charAt(i - n) - 'a']--;   // letter leaving on the left

            if (Arrays.equals(target, window)) return true;
        }

        // only after checking every window
        return false;
    }
}
