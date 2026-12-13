import java.util.HashMap;
import java.util.ArrayList;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer,ArrayList<Integer>> map=new HashMap<>();
        int diff;
        if(nums.length==0)
         return new int[]{-1,-1};
         for(int i=0;i< nums.length;i++){

            map.putIfAbsent(nums[i],new ArrayList<>());
            map.get(nums[i]).add(i);
         }
         for(int i=0;i<nums.length;i++){
            diff=target-nums[i];
           if( map.containsKey(diff)){
            if(map.get(diff).get(0)==i)
            continue;
            return new int[]{map.get(diff).get(0),i};

           }
         }
         return new int[]{-1,-1};

         
    }
}