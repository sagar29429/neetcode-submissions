class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int ans= target-nums[i];
            if(map.containsKey(ans)){
                int previous = map.get(ans);
                return previous<i ? new int[]{previous,i}:new int[]{i,previous};
            }
            map.put(nums[i],i);
        }
        return new int[0];
    }
}
