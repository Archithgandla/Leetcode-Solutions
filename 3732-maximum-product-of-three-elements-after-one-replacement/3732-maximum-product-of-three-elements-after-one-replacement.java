class Solution {
    public long maxProduct(int[] nums) {
        
        long one = Long.MIN_VALUE,two = Long.MIN_VALUE,three = Long.MIN_VALUE;

        for(int num:nums){

            if(Math.abs(num)>=Math.abs(one)){
                three = two;
                two = one;
                one = num;
            }
            else if(Math.abs(num)>=Math.abs(two)){
                three = two;
                two = num;
            }
            else if(Math.abs(num)>=Math.abs(three))
                three = num;
        }

        
        return Math.abs(one)*Math.abs(two)*(long)(1e5);
    }
}


