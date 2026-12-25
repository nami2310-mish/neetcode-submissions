class Solution {
    public boolean hasDuplicate(int[] nums) {
    Set<Integer> noDuplicates= new HashSet<>();
    for(int n: nums){
        if(!noDuplicates.add(n)){
            return true;
        }
   
   
    }
     return false;
}
}