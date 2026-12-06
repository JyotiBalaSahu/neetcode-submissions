class Solution {
    public boolean hasDuplicate(int[] nums) {
        //brute force: check each element 
        //Use set and insertion for true and false
        Set numbers=new HashSet();
        for(int i:nums){
            
            if(!numbers.add(i)){
                return true;
            }
            numbers.add(i);
        }
        return false;
    }
}