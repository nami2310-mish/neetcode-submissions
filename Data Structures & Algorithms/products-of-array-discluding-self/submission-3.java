class Solution {
    public int[] productExceptSelf(int[] nums) {
        List<Integer> list=new ArrayList<>();
         int p=1;
         int n=nums.length;
         int right[]=new int[n];
         int left[]=new int[n];
         int result[]=new int[n];
         right[n-1]=1;
         for(int i=n-2;i>=0;i--){
           right[i]=right[i+1]*nums[i+1];
         }
         left[0]=1;
         result[0]=left[0]*right[0];
        for(int i=1;i<nums.length;i++){
            left[i]=left[i-1]*nums[i-1];
            result[i]=left[i]*right[i];
            }
        
        return result;
        
    }
}  
