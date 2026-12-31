class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int cnt=0;
        int i=0; 
        int j=0;
        double sum=0;
        double maxSum = Double.NEGATIVE_INFINITY;

        while(j<nums.length){
            cnt++;
            if(cnt>k){
                sum -= nums[i++];
                cnt--;
            }
            sum += nums[j];
            if(cnt==k){
                maxSum = Math.max(sum, maxSum);
            }
            
            j++;
        }
        return (maxSum/k);
    }
}
