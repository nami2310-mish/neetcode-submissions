class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int n=s1.length();
        int m=s2.length();
        int target[]=new int[26];
        int window[]=new int[26];
        if(n>m){ 
            return false;
        }

        for(int i=0;i<n;i++){
            target[s1.charAt(i)-'a']++;
            window[s2.charAt(i)-'a']++;
        }
        if(Arrays.equals(target,window)){
            return true;
        }
             for (int i = n; i < m; i++) {
            window[s2.charAt(i) - 'a']++;       // letter entering on the right
            window[s2.charAt(i - n) - 'a']--;   // letter leaving on the left

            if (Arrays.equals(target, window)) return true;
        }


        return false;

      
    }
}
