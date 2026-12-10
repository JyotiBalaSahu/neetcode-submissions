class Solution {
    public int[] twoSum(int[] nums, int target) {
        // the famous question of two sum
        Map<Integer,Integer> map1=new HashMap<>();
        // add nums[i] as key and index as value
        // then check for complement and check index value should not be equal to i
        for(int i=0;i<nums.length;i++){
            map1.put(nums[i],i);
        }
        for(int j=0;j<nums.length;j++){
            int complement=target-nums[j];
            if(map1.containsKey(complement) && map1.get(complement)!=j){
                return new int[]{j,map1.get(complement)};
            }
        }
        return new int[]{};
    }
}
