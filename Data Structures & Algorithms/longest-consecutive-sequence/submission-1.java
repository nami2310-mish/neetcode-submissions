class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set=new HashSet<>();
         for(int i:nums){
            set.add(i);
         }
        int max=0;
        for(int i:nums){
            if(set.contains(i-1)){
                continue;
            }
            int next=i+1;
            int length=1;
            while(set.contains(next)){
                next=next+1;
                length++;
            }
            max=Math.max(max,length);

        }
       return max; 
    }
}
