class Solution {
    public boolean hasDuplicate(int[] nums) {
        
		int nums1[] = new int[nums.length];
		Arrays.fill(nums1,Integer.MIN_VALUE);
        for (int i=0;i<nums.length;i++)
        {
			final int x1 = nums[i];
			//System.out.println(Arrays.toString(nums1));
			//System.out.println(x1);
           if(Arrays.stream(nums1).anyMatch(x-> x==x1)){
                return true;
            }
            else{
                
                nums1[i]=nums[i];
            }
        }
        return false;
    }
}