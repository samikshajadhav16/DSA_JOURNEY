class Solution {
    public int minimumAverageDifference(int[] nums) {
        long preffix[] = new long[nums.length];
        long suffix[] = new long[nums.length];
        long sum=0;
        int index=0;
        for(int i=0;i<nums.length;i++)
        {
            sum +=nums[i];
            long n = sum;
            preffix[i]=(n/(i+1));
        }
        for(int i=0;i<nums.length-1;i++)
        {
            sum -=nums[i];
            long n = sum;
            suffix[i]= (n/(nums.length-(i+1)));
        }

        long diff1 = Math.abs(preffix[0]-suffix[0]);
        for(int i=1;i<preffix.length;i++)
        {
            long diff2 = Math.abs(preffix[i]-suffix[i]);
            if(diff1>diff2) {
                diff1 = diff2;
                index=i;
            }
        }
    return index;
    }
}