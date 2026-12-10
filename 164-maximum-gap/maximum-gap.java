class Solution {
    public int maximumGap(int[] nums) {
        int n=nums.length;
        if(n<2){
            return 0;
            }
            Arrays.sort(nums);
        int max=0;
        for(int i=1;i<n;i++){
            int tem=nums[i]-nums[i-1];
            max=Math.max(tem,max);
        }
        return max;
        
    }
}