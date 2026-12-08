class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum =0;

        for(int num:nums){
            sum+=num;
        }

        long leftsum =0;
        long mindiff = Long.MAX_VALUE;
        int result =0;


        for(int i =0;i<nums.length;i++){
            leftsum +=nums[i];

            long leftavg = leftsum / (i+1);

            long rightavg=0;
            if(i!=nums.length-1){
                rightavg = (sum-leftsum) / (nums.length-1-i);
            }

            long diff = Math.abs(leftavg-rightavg);

            if(diff<mindiff){
                mindiff = diff;
                result = i;
            }
        }

        return result;
    }
}