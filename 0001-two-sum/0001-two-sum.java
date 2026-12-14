import java.util.HashMap;
import java.util.ArrayList;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer,Integer> map=new HashMap<>();
        int diff;
         for(int i=0;i< nums.length;i++){

            map.putIfAbsent(nums[i],i);
         }
        
         for(int i=0;i<nums.length;i++){
            diff=target-nums[i];
           if( map.containsKey(diff) && map.get(diff)!=i){
            return new int[]{map.get(diff),i};

           }
         }
         return new int[]{-1,-1};

         
    }
}